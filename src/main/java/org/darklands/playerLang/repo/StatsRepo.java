package org.darklands.playerLang.repo;

import lombok.Getter;
import lombok.Setter;
import org.bukkit.OfflinePlayer;

import java.util.HashSet;

@Getter @Setter public class StatsRepo {
    public HashSet<OfflinePlayer> statRussia = new HashSet<>();
    public HashSet<OfflinePlayer> statEnglish = new HashSet<>();
    public HashSet<OfflinePlayer> statGermany = new HashSet<>();

    public void addPlayerToLang(OfflinePlayer player, String lang) {
        removePlayerFromAll(player);
        switch (lang.toLowerCase()) {
            case "ru" -> statRussia.add(player);
            case "ge" -> statGermany.add(player);
            default -> statEnglish.add(player);
        }
    }

    public void removePlayerFromAll(OfflinePlayer player) {
        statRussia.remove(player);
        statEnglish.remove(player);
        statGermany.remove(player);
    }

    public String getLangOfPlayer(OfflinePlayer player) {
        if (statRussia.contains(player)) return "ru";
        if (statGermany.contains(player)) return "ge";
        return "en";
    }
}