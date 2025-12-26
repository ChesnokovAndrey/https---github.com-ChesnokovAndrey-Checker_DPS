package com.dpscalculator.model;

public class Resistance {
    private double physicalResistance; // 0-1
    private double elementalResistance; // 0-1
    private double defenseMultiplier; // множитель защиты

    public Resistance() {
        this.physicalResistance = 0.1;
        this.elementalResistance = 0.1;
        this.defenseMultiplier = 0.5;
    }

    public Resistance(double physicalResistance, double elementalResistance,
                      double defenseMultiplier) {
        this.physicalResistance = Math.min(Math.max(physicalResistance, 0), 1);
        this.elementalResistance = Math.min(Math.max(elementalResistance, 0), 1);
        this.defenseMultiplier = defenseMultiplier;
    }

    public double getPhysicalResistance() { return physicalResistance; }
    public void setPhysicalResistance(double physicalResistance) {
        this.physicalResistance = Math.min(Math.max(physicalResistance, 0), 1);
    }

    public double getElementalResistance() { return elementalResistance; }
    public void setElementalResistance(double elementalResistance) {
        this.elementalResistance = Math.min(Math.max(elementalResistance, 0), 1);
    }

    public double getDefenseMultiplier() { return defenseMultiplier; }
    public void setDefenseMultiplier(double defenseMultiplier) {
        this.defenseMultiplier = defenseMultiplier;
    }
}