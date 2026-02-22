package com.tgstart.plugin.commands;

import com.tgstart.plugin.TGStart;
import com.tgstart.plugin.gui.SettingsGUI;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.TabCompleter;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TGStartCommand implements CommandExecutor, TabCompleter {

    private final TGStart plugin;

    public TGStartCommand(TGStart plugin) {
        this.plugin = plugin;
    }

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        if (!sender.hasPermission("tgstart.admin")) {
            sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cYou don't have permission to use this command!"));
            return true;
        }

        if (args.length == 0) {
            sendHelp(sender);
            return true;
        }

        switch (args[0].toLowerCase()) {
            case "start":
                if (plugin.getGraceManager().isGraceModeActive()) {
                    sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cGrace Mode is already active!"));
                } else {
                    plugin.getGraceManager().startGraceMode();
                    sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aGrace Mode started manually!"));
                }
                break;

            case "stop":
                if (!plugin.getGraceManager().isGraceModeActive()) {
                    sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cGrace Mode is not active!"));
                } else {
                    plugin.getGraceManager().stopGraceMode();
                    sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aGrace Mode stopped manually!"));
                }
                break;

            case "reload":
                plugin.reload();
                sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aPlugin reloaded successfully!"));
                break;

            case "settings":
                if (!(sender instanceof Player player)) {
                    sender.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cOnly players can use this command!"));
                    return true;
                }
                SettingsGUI gui = new SettingsGUI(plugin);
                gui.open(player);
                break;

            default:
                sendHelp(sender);
                break;
        }

        return true;
    }

    private void sendHelp(CommandSender sender) {
        sender.sendMessage(plugin.getMessageManager().colorize("&8&m--------------&r &6TGStart &8&m--------------"));
        sender.sendMessage(plugin.getMessageManager().colorize("&e/tgstart start &7- Start Grace Mode"));
        sender.sendMessage(plugin.getMessageManager().colorize("&e/tgstart stop &7- Stop Grace Mode"));
        sender.sendMessage(plugin.getMessageManager().colorize("&e/tgstart reload &7- Reload plugin"));
        sender.sendMessage(plugin.getMessageManager().colorize("&e/tgstart settings &7- Open settings GUI"));
        sender.sendMessage(plugin.getMessageManager().colorize("&8&m---------------------------------"));
    }

    @Override
    public List<String> onTabComplete(CommandSender sender, Command command, String alias, String[] args) {
        if (!sender.hasPermission("tgstart.admin")) {
            return new ArrayList<>();
        }

        if (args.length == 1) {
            return Arrays.asList("start", "stop", "reload", "settings");
        }

        return new ArrayList<>();
    }
}
