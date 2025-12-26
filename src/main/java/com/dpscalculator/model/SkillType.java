package com.dpscalculator.model;

public enum SkillType {
    NORMAL_ATTACK("Базовая атака"),
    ELEMENTAL_SKILL("Доп сила"),
    ULTIMATE("Ультимейт"),
    BUFF("Бонус"),
    DEBUFF("Снижение сопротивления");

    private final String displayName;

    SkillType(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {
        return displayName;
    }
}