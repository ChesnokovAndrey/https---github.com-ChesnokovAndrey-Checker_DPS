package com.dpscalculator.dto;

import java.util.List;

public class TeamRequest {
    private String name;
    private List<CharacterRequest> characters;
    private List<RotationStepRequest> rotation;
    private double rotationDuration;

    public TeamRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<CharacterRequest> getCharacters() {
        return characters;
    }

    public void setCharacters(List<CharacterRequest> characters) {
        this.characters = characters;
    }

    public List<RotationStepRequest> getRotation() {
        return rotation;
    }

    public void setRotation(List<RotationStepRequest> rotation) {
        this.rotation = rotation;
    }

    public double getRotationDuration() {
        return rotationDuration;
    }

    public void setRotationDuration(double rotationDuration) {
        this.rotationDuration = rotationDuration;
    }

    // Вложенные классы тоже должны иметь пустые конструкторы
    public static class CharacterRequest {
        private String id;
        private String name;
        private String type;
        private StatsRequest stats;
        private List<SkillRequest> skills;

        public CharacterRequest() {
        }

        public String getId() { return id; }
        public void setId(String id) { this.id = id; }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public StatsRequest getStats() { return stats; }
        public void setStats(StatsRequest stats) { this.stats = stats; }

        public List<SkillRequest> getSkills() { return skills; }
        public void setSkills(List<SkillRequest> skills) { this.skills = skills; }
    }

    public static class StatsRequest {
        private double attackPower;
        private double critRate;
        private double critDamage;
        private double damageBonus;
        private double energyRecharge;
        private double elementalMastery;

        public StatsRequest() {
        }

        public double getAttackPower() { return attackPower; }
        public void setAttackPower(double attackPower) { this.attackPower = attackPower; }

        public double getCritRate() { return critRate; }
        public void setCritRate(double critRate) { this.critRate = critRate; }

        public double getCritDamage() { return critDamage; }
        public void setCritDamage(double critDamage) { this.critDamage = critDamage; }

        public double getDamageBonus() { return damageBonus; }
        public void setDamageBonus(double damageBonus) { this.damageBonus = damageBonus; }

        public double getEnergyRecharge() { return energyRecharge; }
        public void setEnergyRecharge(double energyRecharge) {
            this.energyRecharge = energyRecharge;
        }

        public double getElementalMastery() { return elementalMastery; }
        public void setElementalMastery(double elementalMastery) {
            this.elementalMastery = elementalMastery;
        }
    }

    public static class SkillRequest {
        private String name;
        private String type;
        private double baseMultiplier;
        private double cooldown;
        private double energyCost;
        private double duration;
        private boolean isAoe;
        private double attackScaling;

        public SkillRequest() {
        }

        public String getName() { return name; }
        public void setName(String name) { this.name = name; }

        public String getType() { return type; }
        public void setType(String type) { this.type = type; }

        public double getBaseMultiplier() { return baseMultiplier; }
        public void setBaseMultiplier(double baseMultiplier) {
            this.baseMultiplier = baseMultiplier;
        }

        public double getCooldown() { return cooldown; }
        public void setCooldown(double cooldown) { this.cooldown = cooldown; }

        public double getEnergyCost() { return energyCost; }
        public void setEnergyCost(double energyCost) { this.energyCost = energyCost; }

        public double getDuration() { return duration; }
        public void setDuration(double duration) { this.duration = duration; }

        public boolean isAoe() { return isAoe; }
        public void setAoe(boolean aoe) { isAoe = aoe; }

        public double getAttackScaling() { return attackScaling; }
        public void setAttackScaling(double attackScaling) {
            this.attackScaling = attackScaling;
        }
    }

    public static class RotationStepRequest {
        private String characterId;
        private String skillType;
        private double timestamp;
        private String description;

        public RotationStepRequest() {
        }

        public String getCharacterId() { return characterId; }
        public void setCharacterId(String characterId) { this.characterId = characterId; }

        public String getSkillType() { return skillType; }
        public void setSkillType(String skillType) { this.skillType = skillType; }

        public double getTimestamp() { return timestamp; }
        public void setTimestamp(double timestamp) { this.timestamp = timestamp; }

        public String getDescription() { return description; }
        public void setDescription(String description) { this.description = description; }
    }
}