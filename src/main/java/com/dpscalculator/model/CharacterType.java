package com.dpscalculator.model;

public enum CharacterType {
    DAMAGE_DEALER("Дамагер"),
    SUB_DAMAGE("Сабдамагер"),
    SUPPORT("Саппорт");

    private final String displayName;

    CharacterType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}