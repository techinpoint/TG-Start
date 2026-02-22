package com.tgstart.plugin.listeners;

import com.tgstart.plugin.TGStart;
import org.bukkit.entity.Player;
import org.bukkit.entity.Projectile;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerJoinEvent;

public class PvPListener implements Listener {

    private final TGStart plugin;

    public PvPListener(TGStart plugin) {
        this.plugin = plugin;
    }

    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public void onPlayerDamage(EntityDamageByEntityEvent event) {
        if (!plugin.getGraceManager().isGraceModeActive()) {
            return;
        }

        if (!(event.getEntity() instanceof Player victim)) {
            return;
        }

        Player attacker = null;

        if (event.getDamager() instanceof Player) {
            attacker = (Player) event.getDamager();
        } else if (event.getDamager() instanceof Projectile projectile) {
            if (projectile.getShooter() instanceof Player) {
                attacker = (Player) projectile.getShooter();
            }
        }

        if (attacker != null) {
            event.setCancelled(true);
            String message = plugin.getMessageManager().getPrefix() +
                           plugin.getMessageManager().colorize(plugin.getMessageManager().getPvpBlockedMessage());
            attacker.sendMessage(message);
        }
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent event) {
        if (plugin.getGraceManager().isGraceModeActive() &&
            plugin.getConfigManager().isBossBarEnabled() &&
            plugin.getBossBarManager().hasBossBar()) {
            plugin.getBossBarManager().addPlayer(event.getPlayer());
        }
    }
}
