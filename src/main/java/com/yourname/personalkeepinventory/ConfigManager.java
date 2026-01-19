package com.yourname.personalkeepinventory;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.logging.Level;

/**
 * ConfigManager handles saving and loading player data
 */
public class ConfigManager {
    
    private final PersonalKeepInventory plugin;
    private File dataFile;
    private FileConfiguration dataConfig;
    
    public ConfigManager(PersonalKeepInventory plugin) {
        this.plugin = plugin;
        setupDataFile();
        setupDefaultConfig();
    }
    
    /**
     * Setup the data file for storing player UUIDs
     */
    private void setupDataFile() {
        dataFile = new File(plugin.getDataFolder(), "players.yml");
        
        if (!dataFile.exists()) {
            dataFile.getParentFile().mkdirs();
            try {
                dataFile.createNewFile();
            } catch (IOException e) {
                plugin.getLogger().log(Level.SEVERE, "Could not create players.yml", e);
            }
        }
        
        dataConfig = YamlConfiguration.loadConfiguration(dataFile);
    }
    
    /**
     * Setup default configuration
     */
    private void setupDefaultConfig() {
        plugin.saveDefaultConfig();
        
        FileConfiguration config = plugin.getConfig();
        
        // Set defaults if not present
        config.addDefault("notify-on-death", true);
        config.addDefault("notify-player", true);
        
        config.options().copyDefaults(true);
        plugin.saveConfig();
    }
    
    /**
     * Load player UUIDs from file
     */
    public Set<UUID> loadPlayers() {
        Set<UUID> players = new HashSet<>();
        
        List<String> uuidStrings = dataConfig.getStringList("players");
        
        for (String uuidString : uuidStrings) {
            try {
                UUID uuid = UUID.fromString(uuidString);
                players.add(uuid);
            } catch (IllegalArgumentException e) {
                plugin.getLogger().warning("Invalid UUID in players.yml: " + uuidString);
            }
        }
        
        return players;
    }
    
    /**
     * Save player UUIDs to file
     */
    public void savePlayers(Set<UUID> players) {
        List<String> uuidStrings = new ArrayList<>();
        
        for (UUID uuid : players) {
            uuidStrings.add(uuid.toString());
        }
        
        dataConfig.set("players", uuidStrings);
        
        try {
            dataConfig.save(dataFile);
        } catch (IOException e) {
            plugin.getLogger().log(Level.SEVERE, "Could not save players.yml", e);
        }
    }
}
