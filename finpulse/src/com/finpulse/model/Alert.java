package com.finpulse.model;

public class Alert implements Comparable<Alert> {
    private int alertId;
    private String description;
    private double riskScore; // Used for prioritization (Heap Sort / priority queue)
    private String type; // e.g. "FRAUD", "HIGH_VALUE"

    public Alert(int alertId, String description, double riskScore, String type) {
        this.alertId = alertId;
        this.description = description;
        this.riskScore = riskScore;
        this.type = type;
    }

    public int getAlertId() {
        return alertId;
    }

    public String getDescription() {
        return description;
    }

    public double getRiskScore() {
        return riskScore;
    }

    public String getType() {
        return type;
    }

    // High risk alerts should have higher priority
    @Override
    public int compareTo(Alert other) {
        return Double.compare(other.riskScore, this.riskScore); 
    }

    @Override
    public String toString() {
        return String.format("Alert[ID: %d, Type: %s, Risk: %.2f, Desc: '%s']",
                alertId, type, riskScore, description);
    }
}
