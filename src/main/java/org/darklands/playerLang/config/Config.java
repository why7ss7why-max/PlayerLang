package org.darklands.playerLang.config;

import org.bukkit.OfflinePlayer;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.plugin.Plugin;
import org.darklands.playerLang.repo.StatsRepo;

import java.util.Set;
import java.util.logging.Level;

public class Config {
    private final Plugin plugin;
    private FileConfiguration config;
    private final StatsRepo statsRepo;

    public Config(Plugin plugin, StatsRepo statsRepo) {
        this.plugin = plugin;
        this.statsRepo = statsRepo;
        plugin.saveDefaultConfig();
        reloadConfig();
        loadConfig();
    }

    private void reloadConfig() {
        try {
            plugin.reloadConfig();
            config = plugin.getConfig();
            plugin.getLogger().info("Configuration reloaded successfully.");
        } catch (Exception e) {
            plugin.getLogger().log(Level.SEVERE, "Failed to reload configuration", e);
            throw new RuntimeException("Configuration reloading failed", e);
        }
    }

    private void loadConfig(){
        config = plugin.getConfig();

        try {
            loadSection("ru", statsRepo.getStatRussia());
            loadSection("en", statsRepo.getStatEnglish());
            loadSection("ge", statsRepo.getStatGermany());
        } catch (Exception e) {
            plugin.getLogger().log(Level.SEVERE, "Failed to load configuration", e);
            throw new RuntimeException("Configuration loading failed: " + e);
        }
    }

    private void loadSection(String lang, Set<OfflinePlayer> set) {
        if (config.isConfigurationSection("stats." + lang)) {
            for (String key : config.getConfigurationSection("stats." + lang).getKeys(false)) {
                set.add(plugin.getServer().getOfflinePlayer(key));
            }
        }
    }

    public void saveConfig() {
        try {
            config.set("stats", null);
            saveSection("ru", statsRepo.getStatRussia());
            saveSection("en", statsRepo.getStatEnglish());
            saveSection("ge", statsRepo.getStatGermany());

            plugin.saveConfig();
        } catch (Exception e) {
            plugin.getLogger().log(Level.SEVERE, "Failed to save configuration", e);
            throw new RuntimeException("Configuration saving failed: " + e);
        }
    }

    private void saveSection(String lang, Set<OfflinePlayer> set) {
        for (OfflinePlayer player : set) {
            config.set("stats." + lang + "." + player.getName(), true);
        }
    }
}