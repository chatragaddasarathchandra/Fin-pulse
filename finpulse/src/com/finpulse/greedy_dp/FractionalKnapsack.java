package com.finpulse.greedy_dp;

import com.finpulse.model.InvestmentAsset;
import java.util.*;

public class FractionalKnapsack {
    public static class Allocation {
        private InvestmentAsset asset;
        private double unitsAllocated;
        private double cost;
        private double expectedReturn;

        public Allocation(InvestmentAsset asset, double unitsAllocated, double cost, double expectedReturn) {
            this.asset = asset;
            this.unitsAllocated = unitsAllocated;
            this.cost = cost;
            this.expectedReturn = expectedReturn;
        }

        public InvestmentAsset getAsset() {
            return asset;
        }

        public double getUnitsAllocated() {
            return unitsAllocated;
        }

        public double getCost() {
            return cost;
        }

        public double getExpectedReturn() {
            return expectedReturn;
        }

        @Override
        public String toString() {
            return String.format("Allocated %.2f units of %s (Cost: $%.2f, Return: $%.2f)",
                    unitsAllocated, asset.getName(), cost, expectedReturn);
        }
    }

    public static List<Allocation> optimizeAllocation(List<InvestmentAsset> assets, double budget) {
        List<InvestmentAsset> sortedAssets = new ArrayList<>(assets);
        // Sort in descending order of profitability ratio (return per unit cost)
        sortedAssets.sort((a, b) -> Double.compare(b.getProfitabilityRatio(), a.getProfitabilityRatio()));

        List<Allocation> allocations = new ArrayList<>();
        double remainingBudget = budget;

        for (InvestmentAsset asset : sortedAssets) {
            if (remainingBudget <= 0) {
                break;
            }

            double totalCostOfAsset = asset.getCost();

            if (totalCostOfAsset <= remainingBudget) {
                // Take the whole asset
                allocations.add(new Allocation(asset, asset.getAvailableUnits(), totalCostOfAsset, asset.getExpectedReturn()));
                remainingBudget -= totalCostOfAsset;
            } else {
                // Take a fraction of the asset
                double fraction = remainingBudget / totalCostOfAsset;
                double unitsToTake = asset.getAvailableUnits() * fraction;
                double cost = pricePerUnitToCost(asset.getPricePerUnit(), unitsToTake);
                double expectedReturn = asset.getExpectedReturnPerUnit() * unitsToTake;

                allocations.add(new Allocation(asset, unitsToTake, cost, expectedReturn));
                remainingBudget = 0; // budget exhausted
            }
        }

        return allocations;
    }

    private static double pricePerUnitToCost(double price, double units) {
        return price * units;
    }
}
