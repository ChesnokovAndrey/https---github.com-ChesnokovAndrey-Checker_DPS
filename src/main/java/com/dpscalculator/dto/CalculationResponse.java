package com.dpscalculator.dto;

import java.util.Map;
import java.util.List;

public class CalculationResponse {
    private double averageDps;
    private double minDps;
    private double maxDps;
    private double standardDeviation;
    private Map<String, Double> characterContributions;
    private List<String> warnings;
    private long simulationTimeMs;

    // Конструктор
    public CalculationResponse(double averageDps, double minDps, double maxDps,
                               double standardDeviation, Map<String, Double> characterContributions,
                               List<String> warnings, long simulationTimeMs) {
        this.averageDps = averageDps;
        this.minDps = minDps;
        this.maxDps = maxDps;
        this.standardDeviation = standardDeviation;
        this.characterContributions = characterContributions;
        this.warnings = warnings;
        this.simulationTimeMs = simulationTimeMs;
    }

    // Геттеры
    public double getAverageDps() { return averageDps; }
    public double getMinDps() { return minDps; }
    public double getMaxDps() { return maxDps; }
    public double getStandardDeviation() { return standardDeviation; }
    public Map<String, Double> getCharacterContributions() { return characterContributions; }
    public List<String> getWarnings() { return warnings; }
    public long getSimulationTimeMs() { return simulationTimeMs; }
}