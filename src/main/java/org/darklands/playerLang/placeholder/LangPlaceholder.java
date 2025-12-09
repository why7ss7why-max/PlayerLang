package org.darklands.playerLang.placeholder;

import me.clip.placeholderapi.PlaceholderAPI;
import me.clip.placeholderapi.expansion.PlaceholderExpansion;
import me.clip.placeholderapi.expansion.Relational;
import org.bukkit.Bukkit;
import org.bukkit.OfflinePlayer;
import org.bukkit.entity.Player;
import org.darklands.playerLang.lang.Language;
import org.jetbrains.annotations.NotNull;

import java.net.URI;
import java.net.URLEncoder;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;

import static org.darklands.playerLang.util.Utils.getLangByPerm;

public class LangPlaceholder extends PlaceholderExpansion implements Relational {
    @Override @NotNull
    public String getAuthor() {
        return "uuun";
    }

    @Override @NotNull
    public String getIdentifier() {
        return "playerlang";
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

        if (identifier.equalsIgnoreCase("prefix")) {
            Language lang = getLangByPerm(viewer);
            if (lang == null) return "";

            return switch (lang) {
                case RUSSIAN -> PlaceholderAPI.setPlaceholders(target, "%luckperms_meta_ru%");
                case GERMAN -> PlaceholderAPI.setPlaceholders(target, "%luckperms_meta_ge%");
                case ENGLISH -> PlaceholderAPI.setPlaceholders(target, "%luckperms_meta_en%");
            };
        }

        if (identifier.startsWith("translatemsg:")) {
            String original = identifier.substring("translatemsg:".length()).replace("_", " ");
            String sourceLang = "ru";
            String targetLang = "en";

            return translate(original, targetLang, sourceLang);
        }

        return "unknown params";
    }

    @Override
    public String onRequest(OfflinePlayer player, @NotNull String params) {
        if(player == null) return null;
        if(player.getName() == null) return null;

        Player bukkitPlayer = Bukkit.getPlayer(player.getName());
        if(bukkitPlayer == null) return null;

        return switch(params.toLowerCase()){
            case "prefix" -> {
                Language lang = getLangByPerm(bukkitPlayer);
                if (lang == null) yield "";

                yield switch (lang) {
                    case RUSSIAN -> PlaceholderAPI.setPlaceholders(bukkitPlayer, "%luckperms_meta_ru%");
                    case GERMAN -> PlaceholderAPI.setPlaceholders(bukkitPlayer, "%luckperms_meta_ge%");
                    case ENGLISH -> PlaceholderAPI.setPlaceholders(bukkitPlayer, "%luckperms_meta_en%");
                };
            }
            case "langhead" -> {
                Language lang = getLangByPerm(bukkitPlayer);
                if (lang == null) yield "unknown";

                yield switch (lang) {
                    case RUSSIAN -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMTZlYWZlZjk4MGQ2MTE3ZGFiZTg5ODJhYzRiNDUwOTg4N2UyYzQ2MjFmNmE4ZmU1YzliNzM1YTgzZDc3NWFkIn19fQ==";
                    case GERMAN -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNWU3ODk5YjQ4MDY4NTg2OTdlMjgzZjA4NGQ5MTczZmU0ODc4ODY0NTM3NzQ2MjZiMjRiZDhjZmVjYzc3YjNmIn19fQ==";
                    case ENGLISH -> "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvNGNhYzk3NzRkYTEyMTcyNDg1MzJjZTE0N2Y3ODMxZjY3YTEyZmRjY2ExY2YwY2I0YjM4NDhkZTZiYzk0YjQifX19";
                };
            }
            case "time" -> {
                Language lang = getLangByPerm(bukkitPlayer);
                if (lang == null) yield "unknown";

                yield switch(lang) {
                    case RUSSIAN -> PlaceholderAPI.setPlaceholders(bukkitPlayer, "%expirytime_auto%");
                    case ENGLISH -> {
                        String time = PlaceholderAPI.setPlaceholders(bukkitPlayer, "%expirytime_auto%");
                        time = time.replaceAll("дн.", "days");
                        time = time.replaceAll("мин", "min");
                        time = time.replaceAll("ч", "h");
                        yield time;
                    }
                    case GERMAN -> {
                        String time = PlaceholderAPI.setPlaceholders(bukkitPlayer, "%expirytime_auto%");
                        time = time.replaceAll("дн.", "Tage");
                        time = time.replaceAll("мин", "Min");
                        time = time.replaceAll("ч", "Std");
                        yield time;
                    }
                };
            }
            case "stats" -> {

            }
            default -> "unknown params";
        };
    }

    public static String translate(String text, String targetLang, String sourceLang) {
        try {
            HttpClient client = HttpClient.newHttpClient();

            String encodedText = URLEncoder.encode(text, StandardCharsets.UTF_8);

            String url = "https://api.mymemory.translated.net/get?q=" +
                    encodedText +
                    "&langpair=" + sourceLang + "%7C" + targetLang;

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            String body = response.body();

            return body.split("\"translatedText\":\"")[1].split("\"")[0];

        } catch (Exception e) {
            e.printStackTrace();
            return text;
        }
    }
}