package com.tgstart.plugin.managers;

import com.tgstart.plugin.TGStart;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.title.Title;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.scheduler.BukkitTask;

import java.time.Duration;

public class GraceManager {

    private final TGStart plugin;
    private boolean graceModeActive = false;
    private BukkitTask graceTask;
    private BukkitTask bossBarTask;
    private long startTime;
    private int graceDuration;

    public GraceManager(TGStart plugin) {
        this.plugin = plugin;
    }

    public void startGraceMode() {
        if (graceModeActive) {
            return;
        }

        graceModeActive = true;
        graceDuration = plugin.getConfigManager().getGraceTime();
        startTime = System.currentTimeMillis();

        broadcastStartMessages();

        if (plugin.getConfigManager().isBossBarEnabled()) {
            plugin.getBossBarManager().createBossBar();
            startBossBarUpdate();
        }

        scheduleReminderAndCountdown();

        graceTask = Bukkit.getScheduler().runTaskLater(plugin, () -> {
            endGraceMode();
        }, graceDuration * 20L);
    }

    public void stopGraceMode() {
        if (!graceModeActive) {
            return;
        }

        graceModeActive = false;

        if (graceTask != null) {
            graceTask.cancel();
        }

        if (bossBarTask != null) {
            bossBarTask.cancel();
        }

        plugin.getBossBarManager().removeAllBossBars();
    }

    private void endGraceMode() {
        graceModeActive = false;

        if (bossBarTask != null) {
            bossBarTask.cancel();
        }

        plugin.getBossBarManager().removeAllBossBars();

        broadcastEndMessages();
    }

    private void broadcastStartMessages() {
        MessageManager msgManager = plugin.getMessageManager();

        String chatMessage = msgManager.getPrefix() + msgManager.colorize(msgManager.getStartMessage());
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(chatMessage);
        }

        Component titleComponent = msgManager.toComponent(msgManager.getStartTitle());
        Component subtitleComponent = msgManager.toComponent(msgManager.getStartSubtitle());

        Title title = Title.title(
            titleComponent,
            subtitleComponent,
            Title.Times.times(
                Duration.ofMillis(500),
                Duration.ofSeconds(3),
                Duration.ofMillis(500)
            )
        );

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showTitle(title);
        }
    }

    private void broadcastEndMessages() {
        MessageManager msgManager = plugin.getMessageManager();

        String chatMessage = msgManager.getPrefix() + msgManager.colorize(msgManager.getEndMessage());
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.sendMessage(chatMessage);
        }

        Component titleComponent = msgManager.toComponent(msgManager.getEndTitle());
        Component subtitleComponent = msgManager.toComponent(msgManager.getEndSubtitle());

        Title title = Title.title(
            titleComponent,
            subtitleComponent,
            Title.Times.times(
                Duration.ofMillis(500),
                Duration.ofSeconds(3),
                Duration.ofMillis(500)
            )
        );

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showTitle(title);
        }
    }

    private void scheduleReminderAndCountdown() {
        int reminderTime = plugin.getConfigManager().getReminderTime();

        if (reminderTime > 0 && reminderTime < graceDuration) {
            long reminderDelay = (graceDuration - reminderTime) * 20L;
            Bukkit.getScheduler().runTaskLater(plugin, this::showReminderTitle, reminderDelay);
        }

        if (plugin.getConfigManager().isCountdownEnabled()) {
            for (int i = 5; i >= 1; i--) {
                final int seconds = i;
                long delay = (graceDuration - i) * 20L;
                Bukkit.getScheduler().runTaskLater(plugin, () -> showCountdownTitle(seconds), delay);
            }
        }
    }

    private void showReminderTitle() {
        MessageManager msgManager = plugin.getMessageManager();
        int reminderTime = plugin.getConfigManager().getReminderTime();

        String timeStr = formatTime(reminderTime);
        String titleStr = msgManager.getReminderTitle().replace("{time}", timeStr);

        Component titleComponent = msgManager.toComponent(titleStr);
        Component subtitleComponent = msgManager.toComponent(msgManager.getReminderSubtitle());

        Title title = Title.title(
            titleComponent,
            subtitleComponent,
            Title.Times.times(
                Duration.ofMillis(500),
                Duration.ofSeconds(2),
                Duration.ofMillis(500)
            )
        );

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showTitle(title);
        }
    }

    private void showCountdownTitle(int seconds) {
        MessageManager msgManager = plugin.getMessageManager();

        String titleStr = msgManager.getCountdownTitle().replace("{seconds}", String.valueOf(seconds));

        Component titleComponent = msgManager.toComponent(titleStr);
        Component subtitleComponent = msgManager.toComponent(msgManager.getCountdownSubtitle());

        Title title = Title.title(
            titleComponent,
            subtitleComponent,
            Title.Times.times(
                Duration.ofMillis(200),
                Duration.ofMillis(800),
                Duration.ofMillis(200)
            )
        );

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showTitle(title);
        }
    }

    private void startBossBarUpdate() {
        bossBarTask = Bukkit.getScheduler().runTaskTimer(plugin, () -> {
            long elapsed = System.currentTimeMillis() - startTime;
            double progress = Math.min(1.0, (double) elapsed / (graceDuration * 1000));
            plugin.getBossBarManager().updateProgress(progress);
        }, 0L, 10L);
    }

    private String formatTime(int totalSeconds) {
        int minutes = totalSeconds / 60;
        int seconds = totalSeconds % 60;

        if (minutes > 0) {
            return minutes + " Minute" + (minutes != 1 ? "s" : "");
        } else {
            return seconds + " Second" + (seconds != 1 ? "s" : "");
        }
    }

    public boolean isGraceModeActive() {
        return graceModeActive;
    }
}
