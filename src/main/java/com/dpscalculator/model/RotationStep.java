package com.dpscalculator.model;

public class RotationStep {
    private String characterId;
    private SkillType skillType;
    private double timestamp; // секунды с начала ротации
    private String description;

    // Убираем @JsonCreator, так как используем Gson
    public RotationStep() {
    }

    public RotationStep(String characterId, SkillType skillType,
                        double timestamp, String description) {
        this.characterId = characterId;
        this.skillType = skillType;
        this.timestamp = timestamp;
        this.description = description;
    }

    // Геттеры и сеттеры
    public String getCharacterId() {
        return characterId;
    }

    public void setCharacterId(String characterId) {
        this.characterId = characterId;
    }

    public SkillType getSkillType() {
        return skillType;
    }

    public void setSkillType(SkillType skillType) {
        this.skillType = skillType;
    }

    public double getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(double timestamp) {
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}