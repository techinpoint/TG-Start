package com.tgstart.plugin.gui;

import com.tgstart.plugin.TGStart;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.HandlerList;
import org.bukkit.event.Listener;
import org.bukkit.event.player.AsyncPlayerChatEvent;

import java.util.function.Consumer;

public class ChatInputListener implements Listener {

    private final TGStart plugin;
    private final Player player;
    private final Consumer<String> callback;
    private boolean processed = false;

    public ChatInputListener(TGStart plugin, Player player, Consumer<String> callback) {
        this.plugin = plugin;
        this.player = player;
        this.callback = callback;
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
    }

    @EventHandler(priority = EventPriority.LOWEST)
    public void onChat(AsyncPlayerChatEvent event) {
        if (processed || !event.getPlayer().equals(player)) {
            return;
        }

        event.setCancelled(true);
        processed = true;

        String message = event.getMessage();

        HandlerList.unregisterAll(this);

        if (message.equalsIgnoreCase("cancel")) {
            player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cCancelled."));
            return;
        }

        callback.accept(message);
    }
}
