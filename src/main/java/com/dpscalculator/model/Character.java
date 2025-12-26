package com.dpscalculator.model;

import java.util.Map;
import java.util.HashMap;

public class Character {
    private String id;
    private String name;
    private CharacterType type;
    private Stats stats;
    private Map<SkillType, Skill> skills;
    private double currentEnergy;
    private Map<SkillType, Double> skillCooldowns;
    private boolean isOnField;

    public Character() {
        this.skills = new HashMap<>();
        this.skillCooldowns = new HashMap<>();
        this.currentEnergy = 0;
        this.isOnField = true;
    }

    public Character(String id, String name, CharacterType type, Stats stats) {
        this();
        this.id = id;
        this.name = name;
        this.type = type;
        this.stats = stats;
    }

    // Геттеры и сеттеры
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public CharacterType getType() { return type; }
    public void setType(CharacterType type) { this.type = type; }

    public Stats getStats() { return stats; }
    public void setStats(Stats stats) { this.stats = stats; }

    public void addSkill(Skill skill) {
        skills.put(skill.getType(), skill);
        skillCooldowns.put(skill.getType(), 0.0);
    }

    public Skill getSkill(SkillType type) {
        return skills.get(type);
    }

    public double getCurrentEnergy() { return currentEnergy; }
    public void setCurrentEnergy(double energy) {
        this.currentEnergy = Math.max(0, Math.min(energy, 100));
    }

    public void gainEnergy(double amount) {
        setCurrentEnergy(currentEnergy + amount * stats.getEnergyRecharge());
    }

    public boolean canUseSkill(SkillType type) {
        Skill skill = skills.get(type);
        if (skill == null) return false;

        boolean hasEnergy = currentEnergy >= skill.getEnergyCost();
        boolean offCooldown = skillCooldowns.getOrDefault(type, 0.0) <= 0;

        return hasEnergy && offCooldown;
    }

    public void useSkill(SkillType type) {
        Skill skill = skills.get(type);
        if (skill == null) return;

        if (canUseSkill(type)) {
            currentEnergy -= skill.getEnergyCost();
            skillCooldowns.put(type, skill.getCooldown());
        }
    }

    public void updateCooldowns(double deltaTime) {
        for (Map.Entry<SkillType, Double> entry : skillCooldowns.entrySet()) {
            if (entry.getValue() > 0) {
                skillCooldowns.put(entry.getKey(), entry.getValue() - deltaTime);
            }
        }
    }

    public boolean isOnField() { return isOnField; }
    public void setOnField(boolean onField) { this.isOnField = onField; }

    public double getSkillCooldown(SkillType type) {
        return skillCooldowns.getOrDefault(type, 0.0);
    }
}