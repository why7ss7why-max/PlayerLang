package org.darklands.playerLang;

import me.neznamy.tab.api.TabAPI;
import me.neznamy.tab.api.TabPlayer;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.darklands.playerLang.command.LangCommand;
import org.darklands.playerLang.listener.PlayerListener;
import org.darklands.playerLang.placeholder.LangPlaceholder;

public final class PlayerLang extends JavaPlugin {
    @Override
    public void onEnable() {
        if(Bukkit.getPluginManager().getPlugin("PlaceholderAPI") != null) {
            new LangPlaceholder().register();
        }

        var command = getCommand("lang");
        if(command != null){
            command.setExecutor(new LangCommand());
        }

        registerEvents(new PlayerListener());

        getLogger().info("Plugin has been enabled!");
    }

    @Override
    public void onDisable() {
        getLogger().info("Plugin has been disabled!");
    }

    private void registerEvents(Listener listener){
        Bukkit.getPluginManager().registerEvents(listener, this);
    }
}