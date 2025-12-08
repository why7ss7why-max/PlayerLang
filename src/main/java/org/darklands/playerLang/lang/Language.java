package org.darklands.playerLang.lang;

public enum Language {
    ENGLISH("en"),
    RUSSIAN("ru"),
    GERMAN("de");

    private final String shortCode;

    Language(String code) {
        this.shortCode = code;
    }

    public String getShort() {
        return shortCode;
    }
}