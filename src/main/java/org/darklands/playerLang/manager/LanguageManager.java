package org.darklands.playerLang.manager;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.darklands.playerLang.lang.Language;
import org.darklands.playerLang.repo.StatsRepo;

import java.util.Locale;

import static org.darklands.playerLang.util.Utils.langToString;
import static org.darklands.playerLang.util.Utils.parse;

public class LanguageManager {
    private final StatsRepo statsRepo;

    public LanguageManager(StatsRepo statsRepo) {
        this.statsRepo = statsRepo;
    }

    public void setLanguage(String lang, Player player, String... args){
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

        // stats
        statsRepo.addPlayerToLang(player, lang);
    }
}