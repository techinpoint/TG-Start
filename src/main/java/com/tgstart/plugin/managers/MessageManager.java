package com.tgstart.plugin.managers;

import com.tgstart.plugin.TGStart;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.serializer.legacy.LegacyComponentSerializer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

public class MessageManager {

    private final TGStart plugin;
    private FileConfiguration messages;
    private File messagesFile;

    public MessageManager(TGStart plugin) {
        this.plugin = plugin;
        loadMessages();
    }

    private void loadMessages() {
        messagesFile = new File(plugin.getDataFolder(), "messages.yml");
        if (!messagesFile.exists()) {
            plugin.saveResource("messages.yml", false);
        }
        messages = YamlConfiguration.loadConfiguration(messagesFile);
    }

    public void reload() {
        messages = YamlConfiguration.loadConfiguration(messagesFile);
    }

    public void save() {
        try {
            messages.save(messagesFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save messages.yml: " + e.getMessage());
        }
    }

    public String getPrefix() {
        return colorize(messages.getString("prefix", "&8[&6TGStart&8] &7"));
    }

    public void setPrefix(String prefix) {
        messages.set("prefix", prefix);
    }

    public String getStartMessage() {
        return messages.getString("start-message", "&aGrace Mode has started! PvP is disabled.");
    }

    public void setStartMessage(String message) {
        messages.set("start-message", message);
    }

    public String getEndMessage() {
        return messages.getString("end-message", "&cGrace Mode has ended! PvP is now enabled.");
    }

    public void setEndMessage(String message) {
        messages.set("end-message", message);
    }

    public String getStartTitle() {
        return messages.getString("start-title", "&6&lGRACE MODE");
    }

    public void setStartTitle(String title) {
        messages.set("start-title", title);
    }

    public String getStartSubtitle() {
        return messages.getString("start-subtitle", "&7PvP is disabled");
    }

    public void setStartSubtitle(String subtitle) {
        messages.set("start-subtitle", subtitle);
    }

    public String getEndTitle() {
        return messages.getString("end-title", "&c&lPVP ENABLED");
    }

    public void setEndTitle(String title) {
        messages.set("end-title", title);
    }

    public String getEndSubtitle() {
        return messages.getString("end-subtitle", "&7Grace Mode has ended");
    }

    public void setEndSubtitle(String subtitle) {
        messages.set("end-subtitle", subtitle);
    }

    public String getReminderTitle() {
        return messages.getString("reminder-title", "&e&l{time} LEFT");
    }

    public void setReminderTitle(String title) {
        messages.set("reminder-title", title);
    }

    public String getReminderSubtitle() {
        return messages.getString("reminder-subtitle", "&7Until Grace Mode ends");
    }

    public void setReminderSubtitle(String subtitle) {
        messages.set("reminder-subtitle", subtitle);
    }

    public String getCountdownTitle() {
        return messages.getString("countdown-title", "&c&l{seconds}");
    }

    public void setCountdownTitle(String title) {
        messages.set("countdown-title", title);
    }

    public String getCountdownSubtitle() {
        return messages.getString("countdown-subtitle", "&7Grace Mode ending...");
    }

    public void setCountdownSubtitle(String subtitle) {
        messages.set("countdown-subtitle", subtitle);
    }

    public String getPvpBlockedMessage() {
        return messages.getString("pvp-blocked", "&cPvP is disabled during Grace Mode!");
    }

    public String colorize(String message) {
        return message.replace("&", "§");
    }

    public Component toComponent(String message) {
        return LegacyComponentSerializer.legacyAmpersand().deserialize(message);
    }

    public FileConfiguration getMessages() {
        return messages;
    }
}
