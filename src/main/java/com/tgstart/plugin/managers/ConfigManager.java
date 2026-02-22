package com.tgstart.plugin.managers;

import com.tgstart.plugin.TGStart;
import org.bukkit.boss.BarColor;
import org.bukkit.boss.BarStyle;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigManager {

    private final TGStart plugin;
    private FileConfiguration config;
    private File configFile;

    public ConfigManager(TGStart plugin) {
        this.plugin = plugin;
        loadConfig();
    }

    private void loadConfig() {
        configFile = new File(plugin.getDataFolder(), "config.yml");
        if (!configFile.exists()) {
            plugin.saveResource("config.yml", false);
        }
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public void reload() {
        config = YamlConfiguration.loadConfiguration(configFile);
    }

    public void save() {
        try {
            config.save(configFile);
        } catch (IOException e) {
            plugin.getLogger().severe("Could not save config.yml: " + e.getMessage());
        }
    }

    public int getGraceTime() {
        return config.getInt("grace-time", 600);
    }

    public void setGraceTime(int seconds) {
        config.set("grace-time", seconds);
    }

    public boolean isBossBarEnabled() {
        return config.getBoolean("bossbar.enabled", true);
    }

    public void setBossBarEnabled(boolean enabled) {
        config.set("bossbar.enabled", enabled);
    }

    public String getBossBarTitle() {
        return config.getString("bossbar.title", "&6Grace Mode Active");
    }

    public void setBossBarTitle(String title) {
        config.set("bossbar.title", title);
    }

    public BarColor getBossBarColor() {
        String colorStr = config.getString("bossbar.color", "YELLOW");
        try {
            return BarColor.valueOf(colorStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return BarColor.YELLOW;
        }
    }

    public void setBossBarColor(BarColor color) {
        config.set("bossbar.color", color.name());
    }

    public BarStyle getBossBarStyle() {
        String styleStr = config.getString("bossbar.style", "SOLID");
        try {
            return BarStyle.valueOf(styleStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return BarStyle.SOLID;
        }
    }

    public void setBossBarStyle(BarStyle style) {
        config.set("bossbar.style", style.name());
    }

    public int getReminderTime() {
        return config.getInt("reminder-time", 180);
    }

    public void setReminderTime(int seconds) {
        config.set("reminder-time", seconds);
    }

    public boolean isCountdownEnabled() {
        return config.getBoolean("countdown.enabled", true);
    }

    public void setCountdownEnabled(boolean enabled) {
        config.set("countdown.enabled", enabled);
    }

    public FileConfiguration getConfig() {
        return config;
    }
}
