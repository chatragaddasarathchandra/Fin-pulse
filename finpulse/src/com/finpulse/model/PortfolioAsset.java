package com.finpulse.model;

public class PortfolioAsset {
    private String name;
    private int cost; // Cost of acquiring this asset package
    private int expectedReturn; // expected return value of this asset package

    public PortfolioAsset(String name, int cost, int expectedReturn) {
        this.name = name;
        this.cost = cost;
        this.expectedReturn = expectedReturn;
    }

    public String getName() {
        return name;
    }

    public int getCost() {
        return cost;
    }

    public int getExpectedReturn() {
        return expectedReturn;
    }

    @Override
    public String toString() {
        return String.format("PortfolioAsset[Name: %s, Cost: $%d, Return: $%d]", name, cost, expectedReturn);
    }
}
