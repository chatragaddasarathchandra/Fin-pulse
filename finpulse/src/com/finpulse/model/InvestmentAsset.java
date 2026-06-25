package com.finpulse.model;

public class InvestmentAsset {
    private String name;
    private double cost; // Total cost for the asset limit
    private double expectedReturn; // Total profit for the asset limit
    private double availableUnits; // Total quantity available (e.g. BTC, gold in grams)
    private double pricePerUnit;

    public InvestmentAsset(String name, double pricePerUnit, double expectedReturnPerUnit, double availableUnits) {
        this.name = name;
        this.pricePerUnit = pricePerUnit;
        this.availableUnits = availableUnits;
        this.cost = pricePerUnit * availableUnits;
        this.expectedReturn = expectedReturnPerUnit * availableUnits;
    }

    public String getName() {
        return name;
    }

    public double getPricePerUnit() {
        return pricePerUnit;
    }

    public double getExpectedReturnPerUnit() {
        return expectedReturn / availableUnits;
    }

    public double getAvailableUnits() {
        return availableUnits;
    }

    public double getCost() {
        return cost;
    }

    public double getExpectedReturn() {
        return expectedReturn;
    }

    // Profitability ratio (Return per unit of cost)
    public double getProfitabilityRatio() {
        return getExpectedReturnPerUnit() / pricePerUnit;
    }

    @Override
    public String toString() {
        return String.format("Asset[Name: %s, Price/Unit: $%.2f, Return/Unit: $%.2f, Available: %.2f]",
                name, pricePerUnit, getExpectedReturnPerUnit(), availableUnits);
    }
}
