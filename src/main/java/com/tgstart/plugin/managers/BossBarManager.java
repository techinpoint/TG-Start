package com.tgstart.plugin.managers;

import com.tgstart.plugin.TGStart;
import net.kyori.adventure.bossbar.BossBar;
import net.kyori.adventure.text.Component;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;

import java.util.HashSet;
import java.util.Set;

public class BossBarManager {

    private final TGStart plugin;
    private BossBar bossBar;
    private final Set<Player> viewers = new HashSet<>();

    public BossBarManager(TGStart plugin) {
        this.plugin = plugin;
    }

    public void createBossBar() {
        if (bossBar != null) {
            removeAllBossBars();
        }

        ConfigManager config = plugin.getConfigManager();
        MessageManager msgManager = plugin.getMessageManager();

        Component title = msgManager.toComponent(config.getBossBarTitle());
        BossBar.Color color = convertColor(config.getBossBarColor());
        BossBar.Overlay overlay = convertStyle(config.getBossBarStyle());

        bossBar = BossBar.bossBar(title, 0.0f, color, overlay);

        for (Player player : Bukkit.getOnlinePlayers()) {
            player.showBossBar(bossBar);
            viewers.add(player);
        }
    }

    public void updateProgress(double progress) {
        if (bossBar != null) {
            bossBar.progress((float) Math.max(0.0, Math.min(1.0, progress)));
        }
    }

    public void addPlayer(Player player) {
        if (bossBar != null && !viewers.contains(player)) {
            player.showBossBar(bossBar);
            viewers.add(player);
        }
    }

    public void removePlayer(Player player) {
        if (bossBar != null && viewers.contains(player)) {
            player.hideBossBar(bossBar);
            viewers.remove(player);
        }
    }

    public void removeAllBossBars() {
        if (bossBar != null) {
            for (Player player : new HashSet<>(viewers)) {
                player.hideBossBar(bossBar);
            }
            viewers.clear();
            bossBar = null;
        }
    }

    private BossBar.Color convertColor(org.bukkit.boss.BarColor bukkitColor) {
        return switch (bukkitColor) {
            case PINK -> BossBar.Color.PINK;
            case BLUE -> BossBar.Color.BLUE;
            case RED -> BossBar.Color.RED;
            case GREEN -> BossBar.Color.GREEN;
            case YELLOW -> BossBar.Color.YELLOW;
            case PURPLE -> BossBar.Color.PURPLE;
            case WHITE -> BossBar.Color.WHITE;
            default -> BossBar.Color.YELLOW;
        };
    }

    private BossBar.Overlay convertStyle(org.bukkit.boss.BarStyle bukkitStyle) {
        return switch (bukkitStyle) {
            case SEGMENTED_6 -> BossBar.Overlay.NOTCHED_6;
            case SEGMENTED_10 -> BossBar.Overlay.NOTCHED_10;
            case SEGMENTED_12 -> BossBar.Overlay.NOTCHED_12;
            case SEGMENTED_20 -> BossBar.Overlay.NOTCHED_20;
            default -> BossBar.Overlay.PROGRESS;
        };
    }

    public boolean hasBossBar() {
        return bossBar != null;
    }
}
