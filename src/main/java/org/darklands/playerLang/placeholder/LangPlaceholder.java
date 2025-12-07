package org.darklands.playerLang.placeholder;

import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.expansion.Relational;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public class LangPlaceholder extends PlaceholderExpansion implements Relational {
    @Override @NotNull
    public String getAuthor() {
        return "uuun";
    }

    @Override @NotNull
    public String getIdentifier() {
        return "rel_playerlang";
    }

    @Override @NotNull
    public String getVersion() {
        return "1.0.0";
    }

    @Override
    public boolean persist() {
        return true;
    }

    @Override
    public String onPlaceholderRequest(Player viewer, Player target, String identifier) {
        if(viewer == null || target == null) return "";

        return switch (identifier.toLowerCase()) {
            case "viewer_name" -> viewer.getName();
            case "target_name" -> target.getName();
            default -> "unknown";
        };
    }
}