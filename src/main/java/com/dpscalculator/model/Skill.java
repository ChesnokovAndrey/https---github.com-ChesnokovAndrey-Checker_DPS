package com.dpscalculator.model;

public class Skill {
    private String name;
    private SkillType type;
    private double baseMultiplier;
    private double cooldown; // секунды
    private double energyCost;
    private double duration; // длительность эффекта
    private boolean isAoe;
    private double attackScaling; // зависимость от силы атаки

    public Skill() {
    }

    public Skill(String name, SkillType type, double baseMultiplier,
                 double cooldown, double energyCost, double duration,
                 boolean isAoe, double attackScaling) {
        this.name = name;
        this.type = type;
        this.baseMultiplier = baseMultiplier;
        this.cooldown = cooldown;
        this.energyCost = energyCost;
        this.duration = duration;
        this.isAoe = isAoe;
        this.attackScaling = attackScaling;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public SkillType getType() {
        return type;
    }

    public void setType(SkillType type) {
        this.type = type;
    }

    public double getBaseMultiplier() {
        return baseMultiplier;
    }

    public void setBaseMultiplier(double baseMultiplier) {
        this.baseMultiplier = baseMultiplier;
    }

    public double getCooldown() {
        return cooldown;
    }

    public void setCooldown(double cooldown) {
        this.cooldown = cooldown;
    }

    public double getEnergyCost() {
        return energyCost;
    }

    public void setEnergyCost(double energyCost) {
        this.energyCost = energyCost;
    }

    public double getDuration() {
        return duration;
    }

    public void setDuration(double duration) {
        this.duration = duration;
    }

    public boolean isAoe() {
        return isAoe;
    }

    public void setAoe(boolean aoe) {
        isAoe = aoe;
    }

    public double getAttackScaling() {
        return attackScaling;
    }

    public void setAttackScaling(double attackScaling) {
        this.attackScaling = attackScaling;
    }
}