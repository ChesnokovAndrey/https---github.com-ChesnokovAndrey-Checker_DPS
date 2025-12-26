package com.dpscalculator.model;

import java.util.ArrayList;
import java.util.List;

public class Team {
    private String id;
    private String name;
    private List<Character> characters;
    private List<RotationStep> rotation;
    private double rotationDuration; // продолжительность ротации в секундах

    public Team() {
        this.characters = new ArrayList<>();
        this.rotation = new ArrayList<>();
    }

    public Team(String id, String name) {
        this();
        this.id = id;
        this.name = name;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Character> getCharacters() { return characters; }
    public void setCharacters(List<Character> characters) { this.characters = characters; }

    public void addCharacter(Character character) {
        characters.add(character);
    }

    public List<RotationStep> getRotation() { return rotation; }
    public void setRotation(List<RotationStep> rotation) { this.rotation = rotation; }

    public double getRotationDuration() { return rotationDuration; }
    public void setRotationDuration(double rotationDuration) {
        this.rotationDuration = rotationDuration;
    }

    public Character getCharacterById(String id) {
        return characters.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }
}