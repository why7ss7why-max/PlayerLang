package org.darklands.playerLang;

import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.darklands.playerLang.command.LangCommand;
import org.darklands.playerLang.config.Config;
import org.darklands.playerLang.listener.PlayerListener;
import org.darklands.playerLang.manager.LanguageManager;
import org.darklands.playerLang.placeholder.LangPlaceholder;
import org.darklands.playerLang.repo.StatsRepo;

public final class PlayerLang extends JavaPlugin {
    private Config config = null;

    @Override
    public void onEnable() {
        if(Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new LangPlaceholder().register();
        }

        StatsRepo statsRepo = new StatsRepo();

        config = new Config(this, statsRepo);

        LanguageManager languageManager = new LanguageManager(statsRepo);

        var command = getCommand("lang");
        if(command != null){
            command.setExecutor(new LangCommand(languageManager));
        }

        registerEvents(new PlayerListener(languageManager));

        getLogger().info("Plugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin has been disabled!");
        if(config != null) config.saveConfig();
    }

    private void registerEvents(Listener listener){
        Bukkit.getPluginManager().registerEvents(listener, this);
    }
}