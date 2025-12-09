package org.darklands.playerLang.listener;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;
import org.darklands.playerLang.lang.Language;
import org.darklands.playerLang.manager.LanguageManager;

import java.util.Locale;

import static org.darklands.playerLang.util.Utils.*;

public class PlayerListener implements Listener {
    private final LanguageManager languageManager;

    public PlayerListener(LanguageManager languageManager) {
        this.languageManager = languageManager;
    }

    @EventHandler
    public void onJoin(PlayerJoinEvent event){
        Player player = event.getPlayer();

        if(getLangByPerm(player) != null){
            Language language = getLangByPerm(player);
            if(language == null) return;
            switch(language){
                case RUSSIAN -> {
                    languageManager.setLanguage("ru", player, "-s");
                    player.sendMessage(parse(Locale.of("ru"), "<prefix>Ваш <yellow>язык <gray>- ").append(langToString(Language.RUSSIAN)));
                }
                case GERMAN -> {
                    languageManager.setLanguage("ge", player, "-s");
                    player.sendMessage(parse(Locale.GERMAN, "<prefix>Ihre <yellow>Sprache <gray>- ").append(langToString(Language.GERMAN)));
                }
                default -> {
                    languageManager.setLanguage("en", player, "-s");
                    player.sendMessage(parse(Locale.ENGLISH, "<prefix>Your <yellow>language <gray>- ").append(langToString(Language.ENGLISH)));
                }
            }
            return;
        }

        Locale locale = player.locale();
        Language lang = getLangByLocale(locale);
        if(lang == Language.RUSSIAN){
            languageManager.setLanguage("ru", player, "-s");
            player.sendMessage(parse(locale, "<prefix>Мы <green>автоматически <white>определили <gray>Ваш <yellow>язык<white> на <gray>- <green>").append(langToString(lang)));
            player.sendMessage(parse(locale, "<prefix>Произошла <red>ошибка<white>? <green><click:run_command:'/lang'><hover:show_text:'<white>Нажмите <gray>[<green>ЛКМ<gray>]<white, чтобы <green>открыть'>[Изменить язык]</hover></click>"));
            return;
        }
        if(lang == Language.GERMAN){
            languageManager.setLanguage("ge", player, "-s");
            player.sendMessage(parse(locale, "<prefix>Wir haben <green>automatisch <white>Ihre <gray>Sprache <white>auf <gray>- <green>").append(langToString(lang)));
            player.sendMessage(parse(locale, "<prefix>Ein <red>Fehler<white> ist aufgetreten? <green><click:run_command:'/lang'><hover:show_text:'<white>Klicken Sie <gray>[<green>LKM<gray>]<white>, um <green>zu öffnen'>[Sprache ändern]</hover></click>"));
            return;
        }

        languageManager.setLanguage("en", player, "-s");
        player.sendMessage(parse(locale, "<prefix>We have <green>automatically <white>detected <gray>your <yellow>language<white> as <gray>- <green>").append(langToString(lang)));
        player.sendMessage(parse(locale, "<prefix>An <red>error<white> occurred? <green><click:run_command:'/lang'><hover:show_text:'<white>Click <gray>[<green>LMB<gray>]<white> to <green>open'>[Change language]</hover></click>"));
    }
}