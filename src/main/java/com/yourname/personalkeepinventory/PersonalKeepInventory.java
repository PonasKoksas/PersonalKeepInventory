package com.yourname.personalkeepinventory;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.plugin.java.JavaPlugin;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * PersonalKeepInventory Plugin
 * 
 * Allows admins to toggle keep inventory for specific players independently
 * of the global keepInventory gamerule.
 * 
 * Features:
 * - Per-player keep inventory settings
 * - Persistent across server restarts
 * - Admin commands to manage settings
 * - Works independently of gamerule
 */
public class PersonalKeepInventory extends JavaPlugin implements Listener {
    
    private Set<UUID> keepInventoryPlayers;
    private ConfigManager configManager;
    
    @Override
    public void onEnable() {
        // Initialize configuration manager
        configManager = new ConfigManager(this);
        
        // Load saved player data
        keepInventoryPlayers = configManager.loadPlayers();
        
        // Register event listener
        getServer().getPluginManager().registerEvents(this, this);
        
        // Register commands
        getCommand("pki").setExecutor(this);
        getCommand("personalkeepinventory").setExecutor(this);
        
        getLogger().info("PersonalKeepInventory has been enabled!");
        getLogger().info("Loaded " + keepInventoryPlayers.size() + " players with keep inventory enabled");
    }
    
    @Override
    public void onDisable() {
        // Save player data
        configManager.savePlayers(keepInventoryPlayers);
        getLogger().info("PersonalKeepInventory has been disabled!");
    }
    
    /**
     * Handle player death events
     */
    @EventHandler
    public void onPlayerDeath(PlayerDeathEvent event) {
        Player player = event.getEntity();
        
        // Check if this player has personal keep inventory enabled
        if (keepInventoryPlayers.contains(player.getUniqueId())) {
            // Prevent drops and experience loss
            event.setKeepInventory(true);
            event.setKeepLevel(true);
            event.getDrops().clear();
            event.setDroppedExp(0);
            
            // Optional: Send message to player
            if (getConfig().getBoolean("notify-on-death", true)) {
                player.sendMessage(ChatColor.GREEN + "Your items were kept due to personal keep inventory!");
            }
        }
    }
    
    /**
     * Handle plugin commands
     */
    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {
        String cmdName = command.getName().toLowerCase();
        
        if (!cmdName.equals("pki") && !cmdName.equals("personalkeepinventory")) {
            return false;
        }
        
        // Check permission
        if (!sender.hasPermission("personalkeepinventory.admin")) {
            sender.sendMessage(ChatColor.RED + "You don't have permission to use this command!");
            return true;
        }
        
        // Show help if no arguments
        if (args.length == 0) {
            showHelp(sender);
            return true;
        }
        
        String subCommand = args[0].toLowerCase();
        
        switch (subCommand) {
            case "enable":
            case "on":
                return handleEnable(sender, args);
                
            case "disable":
            case "off":
                return handleDisable(sender, args);
                
            case "toggle":
                return handleToggle(sender, args);
                
            case "check":
            case "status":
                return handleCheck(sender, args);
                
            case "list":
                return handleList(sender);
                
            case "reload":
                return handleReload(sender);
                
            case "help":
                showHelp(sender);
                return true;
                
            default:
                sender.sendMessage(ChatColor.RED + "Unknown subcommand: " + subCommand);
                showHelp(sender);
                return true;
        }
    }
    
    /**
     * Enable keep inventory for a player
     */
    private boolean handleEnable(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /pki enable <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player not found: " + args[1]);
            return true;
        }
        
        UUID targetUUID = target.getUniqueId();
        
        if (keepInventoryPlayers.contains(targetUUID)) {
            sender.sendMessage(ChatColor.YELLOW + target.getName() + " already has keep inventory enabled!");
            return true;
        }
        
        keepInventoryPlayers.add(targetUUID);
        configManager.savePlayers(keepInventoryPlayers);
        
        sender.sendMessage(ChatColor.GREEN + "Enabled keep inventory for " + target.getName());
        
        if (getConfig().getBoolean("notify-player", true)) {
            target.sendMessage(ChatColor.GREEN + "Keep inventory has been enabled for you!");
        }
        
        return true;
    }
    
    /**
     * Disable keep inventory for a player
     */
    private boolean handleDisable(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /pki disable <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player not found: " + args[1]);
            return true;
        }
        
        UUID targetUUID = target.getUniqueId();
        
        if (!keepInventoryPlayers.contains(targetUUID)) {
            sender.sendMessage(ChatColor.YELLOW + target.getName() + " doesn't have keep inventory enabled!");
            return true;
        }
        
        keepInventoryPlayers.remove(targetUUID);
        configManager.savePlayers(keepInventoryPlayers);
        
        sender.sendMessage(ChatColor.GREEN + "Disabled keep inventory for " + target.getName());
        
        if (getConfig().getBoolean("notify-player", true)) {
            target.sendMessage(ChatColor.YELLOW + "Keep inventory has been disabled for you!");
        }
        
        return true;
    }
    
    /**
     * Toggle keep inventory for a player
     */
    private boolean handleToggle(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /pki toggle <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player not found: " + args[1]);
            return true;
        }
        
        UUID targetUUID = target.getUniqueId();
        
        if (keepInventoryPlayers.contains(targetUUID)) {
            // Currently enabled, disable it
            keepInventoryPlayers.remove(targetUUID);
            sender.sendMessage(ChatColor.GREEN + "Disabled keep inventory for " + target.getName());
            if (getConfig().getBoolean("notify-player", true)) {
                target.sendMessage(ChatColor.YELLOW + "Keep inventory has been disabled for you!");
            }
        } else {
            // Currently disabled, enable it
            keepInventoryPlayers.add(targetUUID);
            sender.sendMessage(ChatColor.GREEN + "Enabled keep inventory for " + target.getName());
            if (getConfig().getBoolean("notify-player", true)) {
                target.sendMessage(ChatColor.GREEN + "Keep inventory has been enabled for you!");
            }
        }
        
        configManager.savePlayers(keepInventoryPlayers);
        return true;
    }
    
    /**
     * Check if a player has keep inventory enabled
     */
    private boolean handleCheck(CommandSender sender, String[] args) {
        if (args.length < 2) {
            sender.sendMessage(ChatColor.RED + "Usage: /pki check <player>");
            return true;
        }
        
        Player target = Bukkit.getPlayer(args[1]);
        if (target == null) {
            sender.sendMessage(ChatColor.RED + "Player not found: " + args[1]);
            return true;
        }
        
        UUID targetUUID = target.getUniqueId();
        boolean hasKeepInventory = keepInventoryPlayers.contains(targetUUID);
        
        if (hasKeepInventory) {
            sender.sendMessage(ChatColor.GREEN + target.getName() + " has keep inventory ENABLED");
        } else {
            sender.sendMessage(ChatColor.RED + target.getName() + " has keep inventory DISABLED");
        }
        
        return true;
    }
    
    /**
     * List all players with keep inventory enabled
     */
    private boolean handleList(CommandSender sender) {
        if (keepInventoryPlayers.isEmpty()) {
            sender.sendMessage(ChatColor.YELLOW + "No players have keep inventory enabled");
            return true;
        }
        
        sender.sendMessage(ChatColor.GREEN + "Players with keep inventory enabled:");
        
        for (UUID uuid : keepInventoryPlayers) {
            Player player = Bukkit.getPlayer(uuid);
            if (player != null) {
                // Player is online
                sender.sendMessage(ChatColor.WHITE + "  - " + player.getName() + ChatColor.GREEN + " (online)");
            } else {
                // Player is offline, show UUID
                sender.sendMessage(ChatColor.GRAY + "  - " + Bukkit.getOfflinePlayer(uuid).getName() + " (offline)");
            }
        }
        
        sender.sendMessage(ChatColor.GOLD + "Total: " + keepInventoryPlayers.size() + " players");
        
        return true;
    }
    
    /**
     * Reload configuration
     */
    private boolean handleReload(CommandSender sender) {
        reloadConfig();
        keepInventoryPlayers = configManager.loadPlayers();
        sender.sendMessage(ChatColor.GREEN + "Configuration reloaded! Loaded " + keepInventoryPlayers.size() + " players");
        return true;
    }
    
    /**
     * Show help message
     */
    private void showHelp(CommandSender sender) {
        sender.sendMessage(ChatColor.GOLD + "===== PersonalKeepInventory Help =====");
        sender.sendMessage(ChatColor.YELLOW + "/pki enable <player>" + ChatColor.WHITE + " - Enable keep inventory for a player");
        sender.sendMessage(ChatColor.YELLOW + "/pki disable <player>" + ChatColor.WHITE + " - Disable keep inventory for a player");
        sender.sendMessage(ChatColor.YELLOW + "/pki toggle <player>" + ChatColor.WHITE + " - Toggle keep inventory for a player");
        sender.sendMessage(ChatColor.YELLOW + "/pki check <player>" + ChatColor.WHITE + " - Check player's keep inventory status");
        sender.sendMessage(ChatColor.YELLOW + "/pki list" + ChatColor.WHITE + " - List all players with keep inventory");
        sender.sendMessage(ChatColor.YELLOW + "/pki reload" + ChatColor.WHITE + " - Reload configuration");
        sender.sendMessage(ChatColor.YELLOW + "/pki help" + ChatColor.WHITE + " - Show this help message");
        sender.sendMessage(ChatColor.GOLD + "Aliases: /pki or /personalkeepinventory");
    }
}
