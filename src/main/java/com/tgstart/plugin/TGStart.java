package com.tgstart.plugin;

import com.tgstart.plugin.commands.TGStartCommand;
import com.tgstart.plugin.listeners.PvPListener;
import com.tgstart.plugin.managers.BossBarManager;
import com.tgstart.plugin.managers.ConfigManager;
import com.tgstart.plugin.managers.GraceManager;
import com.tgstart.plugin.managers.MessageManager;
import org.bukkit.plugin.java.JavaPlugin;

public class TGStart extends JavaPlugin {

    private ConfigManager configManager;
    private MessageManager messageManager;
    private GraceManager graceManager;
    private BossBarManager bossBarManager;

    @Override
    public void onEnable() {
        this.configManager = new ConfigManager(this);
        this.messageManager = new MessageManager(this);
        this.bossBarManager = new BossBarManager(this);
        this.graceManager = new GraceManager(this);

        getServer().getPluginManager().registerEvents(new PvPListener(this), this);

        getCommand("tgstart").setExecutor(new TGStartCommand(this));

        graceManager.startGraceMode();

        getLogger().info("TGStart has been enabled!");
    }

    @Override
    public void onDisable() {
        if (graceManager != null) {
            graceManager.stopGraceMode();
        }
        if (bossBarManager != null) {
            bossBarManager.removeAllBossBars();
        }
        getLogger().info("TGStart has been disabled!");
    }

    public void reload() {
        configManager.reload();
        messageManager.reload();
        if (graceManager.isGraceModeActive()) {
            graceManager.stopGraceMode();
        }
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public MessageManager getMessageManager() {
        return messageManager;
    }

    public GraceManager getGraceManager() {
        return graceManager;
    }

    public BossBarManager getBossBarManager() {
        return bossBarManager;
    }
}
