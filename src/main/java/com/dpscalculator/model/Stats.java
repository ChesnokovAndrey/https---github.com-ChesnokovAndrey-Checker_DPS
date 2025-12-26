package com.dpscalculator.model;

public class Stats {
    private double attackPower;
    private double critRate; // 0-1
    private double critDamage; // множитель, например 2.0
    private double damageBonus; // множитель
    private double energyRecharge;

    public Stats() {}

    public Stats(double attackPower, double critRate, double critDamage,
                 double damageBonus, double energyRecharge) {
        this.attackPower = attackPower;
        this.critRate = Math.min(critRate, 1.0);
        this.critDamage = critDamage;
        this.damageBonus = damageBonus;
        this.energyRecharge = energyRecharge;
    }

    public double getAttackPower() { return attackPower; }
    public void setAttackPower(double attackPower) { this.attackPower = attackPower; }

    public double getCritRate() { return critRate; }
    public void setCritRate(double critRate) { this.critRate = Math.min(critRate, 1.0); }

    public double getCritDamage() { return critDamage; }
    public void setCritDamage(double critDamage) { this.critDamage = critDamage; }

    public double getDamageBonus() { return damageBonus; }
    public void setDamageBonus(double damageBonus) { this.damageBonus = damageBonus; }

    public double getEnergyRecharge() { return energyRecharge; }
    public void setEnergyRecharge(double energyRecharge) { this.energyRecharge = energyRecharge; }
}