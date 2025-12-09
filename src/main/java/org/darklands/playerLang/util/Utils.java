package org.darklands.playerLang.util;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.minimessage.MiniMessage;
import org.bukkit.entity.Player;
import org.darklands.playerLang.lang.Language;

import java.util.Locale;

public final class Utils {
    public Utils(){}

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