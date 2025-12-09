package org.darklands.playerLang.command;

import org.bukkit.Bukkit;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.darklands.playerLang.lang.Language;
import org.darklands.playerLang.manager.LanguageManager;
import org.jetbrains.annotations.NotNull;

import java.util.Locale;

import static org.darklands.playerLang.util.Utils.*;

public class LangCommand implements CommandExecutor {
    private final LanguageManager languageManager;

    public LangCommand(LanguageManager languageManager) {
        this.languageManager = languageManager;
    }

    @Override
    public boolean onCommand(@NotNull CommandSender sender, @NotNull Command command, @NotNull String label, @NotNull String @NotNull [] args) {
        if(!(sender instanceof Player player)){
            sender.sendMessage(parse(Locale.of("ru"), "<prefix>Вы <red>не игрок<white>!"));
            return true;
        }

        if(args.length < 1){
            Bukkit.dispatchCommand(Bukkit.getConsoleSender(), "dmenu open lang " + player.getName());
            return true;
        }

        Locale locale = player.locale();

        switch(args[0].toLowerCase()){
            case "ru" -> languageManager.setLanguage("ru", player);
            case "en" -> languageManager.setLanguage("en", player);
            case "ge" -> languageManager.setLanguage("ge", player);
            default -> {
                Language lang = getLangByLocale(locale);

                if(lang == Language.RUSSIAN){
                    player.sendMessage(parse(locale, "<prefix>Неизвестный <red>код<white> языка!"));
                } else if(lang == Language.GERMAN){
                    player.sendMessage(parse(locale, "<prefix>Unbekannter <red>Sprach<white> code!"));
                } else {
                    player.sendMessage(parse(locale, "<prefix>Unknown <red>language<white> code!"));
                }
            }
        }

        return true;
    }
}