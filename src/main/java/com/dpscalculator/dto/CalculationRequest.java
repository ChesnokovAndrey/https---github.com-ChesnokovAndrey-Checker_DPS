package com.dpscalculator.dto;

public class CalculationRequest {
    private String teamId;
    private ResistanceRequest enemyResistance;
    private int simulationCount;
    private double simulationDuration; // секунды

    // Пустой конструктор для Gson
    public CalculationRequest() {
    }

    // Геттеры и сеттеры
    public String getTeamId() {
        return teamId;
    }

    public void setTeamId(String teamId) {
        this.teamId = teamId;
    }

    public ResistanceRequest getEnemyResistance() {
        return enemyResistance;
    }

    public void setEnemyResistance(ResistanceRequest enemyResistance) {
        this.enemyResistance = enemyResistance;
    }

    public int getSimulationCount() {
        return simulationCount;
    }

    public void setSimulationCount(int simulationCount) {
        this.simulationCount = simulationCount;
    }

    public double getSimulationDuration() {
        return simulationDuration;
    }

    public void setSimulationDuration(double simulationDuration) {
        this.simulationDuration = simulationDuration;
    }

    public static class ResistanceRequest {
        private double physicalResistance;
        private double elementalResistance;
        private double defenseMultiplier;

        public ResistanceRequest() {
        }

        // Геттеры и сеттеры
        public double getPhysicalResistance() {
            return physicalResistance;
        }

        public void setPhysicalResistance(double physicalResistance) {
            this.physicalResistance = physicalResistance;
        }

        public double getElementalResistance() {
            return elementalResistance;
        }

        public void setElementalResistance(double elementalResistance) {
            this.elementalResistance = elementalResistance;
        }

        public double getDefenseMultiplier() {
            return defenseMultiplier;
        }

        public void setDefenseMultiplier(double defenseMultiplier) {
            this.defenseMultiplier = defenseMultiplier;
        }
    }
}