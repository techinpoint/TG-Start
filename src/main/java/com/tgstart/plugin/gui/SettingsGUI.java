package com.tgstart.plugin.gui;

import com.tgstart.plugin.TGStart;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.boss.BarColor;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SettingsGUI implements Listener, InventoryHolder {

    private final TGStart plugin;
    private final Inventory inventory;
    private final Map<String, Object> pendingChanges = new HashMap<>();

    public SettingsGUI(TGStart plugin) {
        this.plugin = plugin;
        this.inventory = Bukkit.createInventory(this, 54, Component.text("TGStart Settings").color(NamedTextColor.DARK_GRAY).decoration(TextDecoration.BOLD, true));
        plugin.getServer().getPluginManager().registerEvents(this, plugin);
        setupItems();
    }

    private void setupItems() {
        inventory.setItem(10, createItem(Material.CLOCK, "&6Grace Time", "&7Current: &e" + plugin.getConfigManager().getGraceTime() + " seconds", "", "&eClick to edit"));

        inventory.setItem(12, createItem(Material.EXPERIENCE_BOTTLE, "&6BossBar Enabled", "&7Current: &e" + plugin.getConfigManager().isBossBarEnabled(), "", "&eClick to toggle"));

        inventory.setItem(14, createItem(Material.YELLOW_DYE, "&6BossBar Color", "&7Current: &e" + plugin.getConfigManager().getBossBarColor().name(), "", "&eClick to change"));

        inventory.setItem(16, createItem(Material.NAME_TAG, "&6BossBar Title", "&7Current: &e" + plugin.getConfigManager().getBossBarTitle(), "", "&eClick to edit in chat"));

        inventory.setItem(28, createItem(Material.PAPER, "&6Start Chat Message", "&7Current:", "&e" + plugin.getMessageManager().getStartMessage(), "", "&eClick to edit in chat"));

        inventory.setItem(30, createItem(Material.PAPER, "&6End Chat Message", "&7Current:", "&e" + plugin.getMessageManager().getEndMessage(), "", "&eClick to edit in chat"));

        inventory.setItem(32, createItem(Material.OAK_SIGN, "&6Start Title", "&7Current: &e" + plugin.getMessageManager().getStartTitle(), "", "&eClick to edit in chat"));

        inventory.setItem(34, createItem(Material.OAK_SIGN, "&6End Title", "&7Current: &e" + plugin.getMessageManager().getEndTitle(), "", "&eClick to edit in chat"));

        inventory.setItem(49, createItem(Material.EMERALD_BLOCK, "&a&lSAVE CHANGES", "&7Click to save all changes", "&7to config files"));

        inventory.setItem(45, createItem(Material.BARRIER, "&c&lCANCEL", "&7Close without saving"));
    }

    public void open(Player player) {
        player.openInventory(inventory);
    }

    @EventHandler
    public void onInventoryClick(InventoryClickEvent event) {
        if (!(event.getInventory().getHolder() instanceof SettingsGUI)) {
            return;
        }

        event.setCancelled(true);

        if (!(event.getWhoClicked() instanceof Player player)) {
            return;
        }

        ItemStack clicked = event.getCurrentItem();
        if (clicked == null || clicked.getType() == Material.AIR) {
            return;
        }

        int slot = event.getSlot();

        switch (slot) {
            case 10:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new grace time in seconds in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    try {
                        int seconds = Integer.parseInt(input);
                        pendingChanges.put("grace-time", seconds);
                        player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aGrace time will be set to &e" + seconds + " &aseconds when you save."));
                        Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                    } catch (NumberFormatException e) {
                        player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cInvalid number!"));
                        Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                    }
                });
                break;

            case 12:
                boolean currentBossBar = (boolean) pendingChanges.getOrDefault("bossbar-enabled", plugin.getConfigManager().isBossBarEnabled());
                pendingChanges.put("bossbar-enabled", !currentBossBar);
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aBossBar toggled! Remember to save."));
                break;

            case 14:
                BarColor currentColor = plugin.getConfigManager().getBossBarColor();
                BarColor[] colors = BarColor.values();
                int currentIndex = 0;
                for (int i = 0; i < colors.length; i++) {
                    if (colors[i] == currentColor) {
                        currentIndex = i;
                        break;
                    }
                }
                BarColor nextColor = colors[(currentIndex + 1) % colors.length];
                pendingChanges.put("bossbar-color", nextColor);
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aBossBar color changed to &e" + nextColor.name() + "&a! Remember to save."));
                break;

            case 16:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new BossBar title in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    pendingChanges.put("bossbar-title", input);
                    player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aBossBar title will be changed when you save."));
                    Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                });
                break;

            case 28:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new start chat message in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    pendingChanges.put("start-message", input);
                    player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aStart message will be changed when you save."));
                    Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                });
                break;

            case 30:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new end chat message in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    pendingChanges.put("end-message", input);
                    player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aEnd message will be changed when you save."));
                    Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                });
                break;

            case 32:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new start title in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    pendingChanges.put("start-title", input);
                    player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aStart title will be changed when you save."));
                    Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                });
                break;

            case 34:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eEnter new end title in chat (or type 'cancel'):"));
                new ChatInputListener(plugin, player, input -> {
                    pendingChanges.put("end-title", input);
                    player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aEnd title will be changed when you save."));
                    Bukkit.getScheduler().runTaskLater(plugin, () -> open(player), 20L);
                });
                break;

            case 49:
                saveChanges(player);
                player.closeInventory();
                break;

            case 45:
                player.closeInventory();
                player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&cCancelled without saving."));
                break;
        }
    }

    private void saveChanges(Player player) {
        if (pendingChanges.isEmpty()) {
            player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&eNo changes to save."));
            return;
        }

        for (Map.Entry<String, Object> entry : pendingChanges.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();

            switch (key) {
                case "grace-time":
                    plugin.getConfigManager().setGraceTime((int) value);
                    break;
                case "bossbar-enabled":
                    plugin.getConfigManager().setBossBarEnabled((boolean) value);
                    break;
                case "bossbar-color":
                    plugin.getConfigManager().setBossBarColor((BarColor) value);
                    break;
                case "bossbar-title":
                    plugin.getConfigManager().setBossBarTitle((String) value);
                    break;
                case "start-message":
                    plugin.getMessageManager().setStartMessage((String) value);
                    break;
                case "end-message":
                    plugin.getMessageManager().setEndMessage((String) value);
                    break;
                case "start-title":
                    plugin.getMessageManager().setStartTitle((String) value);
                    break;
                case "end-title":
                    plugin.getMessageManager().setEndTitle((String) value);
                    break;
            }
        }

        plugin.getConfigManager().save();
        plugin.getMessageManager().save();
        pendingChanges.clear();

        player.sendMessage(plugin.getMessageManager().colorize(plugin.getMessageManager().getPrefix() + "&aAll changes saved successfully!"));
    }

    private ItemStack createItem(Material material, String name, String... lore) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        meta.displayName(Component.text(plugin.getMessageManager().colorize(name)).decoration(TextDecoration.ITALIC, false));

        List<Component> loreList = new ArrayList<>();
        for (String line : lore) {
            loreList.add(Component.text(plugin.getMessageManager().colorize(line)).decoration(TextDecoration.ITALIC, false));
        }
        meta.lore(loreList);

        item.setItemMeta(meta);
        return item;
    }

    @Override
    public Inventory getInventory() {
        return inventory;
    }
}
