package org.darklands.playerLang.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.darklands.playerLang.lang.Language;

import java.util.Locale;

public class Utils {
    public static Component parse(Locale locale, String text) {
        if (text == null || text.isEmpty()) {
            return Component.empty();
        }
        if(getLangByLocale(locale) == Language.RUSSIAN){
            text = text.replace("<prefix>", "<gray>[<yellow>Язык<gray>] <white>");
        } else if(getLangByLocale(locale) == Language.GERMAN){
            text = text.replace("<prefix>", "<gray>[<yellow>Sprache<gray>] <white>");
        } else {
            text = text.replace("<prefix>", "<gray>[<yellow>Language<gray>] <white>");
        }
        return MiniMessage.miniMessage().deserialize("<!i>" + text);
    }

    public static Language getLangByLocale(Locale locale){
        String lang = locale.getLanguage();

        return switch(lang){
            case "ru" -> Language.RUSSIAN;
            case "de" -> Language.GERMAN;
            default -> Language.ENGLISH;
        };
    }

    public static void setLanguage(String lang, Player player, String... args){
        Locale locale;
        boolean silent = args.length > 0 && args[0].equals("-s");

        switch(lang){
            case "en" -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove ge");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove ru");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add en");

                if(player.isOp()){
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission unset server.lang.en");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.ru false");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.ge false");
                }

                locale = Locale.ENGLISH;
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add en");

                if (!silent) {
                    player.sendMessage(parse(locale, "<prefix>You <green>have set <white>the <yellow>language<white> to <gray>- ")
                            .append(langToString(Language.ENGLISH)));
                }
            }
            case "ge" -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove en");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove ru");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add ge");

                if(player.isOp()){
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission unset server.lang.ge");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.ru false");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.en false");
                }

                locale = Locale.GERMAN;
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add ge");

                if (!silent) {
                    player.sendMessage(parse(locale, "<prefix>Sie <green>haben die <white>Sprache auf <gray>- ")
                            .append(langToString(Language.GERMAN)));
                    player.sendMessage(parse(locale, "<prefix>Die <yellow>Sprache <white>befindet <green>sich noch <white>in der <red>Entwicklung<white>. Bitte melden <gray>Sie <white>alle <red>Fehler<white>."));
                }
            }

            case "ru" -> {
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove ge");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent remove en");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add ru");

                if(player.isOp()){
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission unset server.lang.ru");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.en false");
                    Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " permission set server.lang.ge false");
                }

                locale = Locale.of("ru");
                Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "lp user " + player.getName() + " parent add ru");

                if (!silent) {
                    player.sendMessage(parse(locale, "<prefix>Вы <green>установили <yellow>язык<white> на <gray>- ")
                            .append(langToString(Language.RUSSIAN)));
                }
            }
        }
    }

    public static Language getLangByPerm(Player player){
        if(player.hasPermission("server.lang.ru")){
            return Language.RUSSIAN;
        } else if(player.hasPermission("server.lang.ge")){
            return Language.GERMAN;
        } else if (player.hasPermission("server.lang.en")) {
            return Language.ENGLISH;
        }

        return null;
    }

    public static Component langToString(Language language){
        return switch(language){
            case RUSSIAN -> parse(Locale.of("ru"), "<white>Ру<blue>сск<red>ий");
            case GERMAN -> parse(Locale.of("ge"), "<dark_gray>Deut<yellow>sch<red>land");
            default -> parse(Locale.of("en"), "<blue>E<white>n<red>g<white>l<red>i<white>s<blue>h");
        };
    }
}