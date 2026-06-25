package com.finpulse.greedy_dp;

import com.finpulse.model.PortfolioAsset;
import java.util.*;

public class Knapsack01 {
    public static class PortfolioResult {
        private List<PortfolioAsset> selectedAssets;
        private int totalReturn;
        private int totalCost;

        public PortfolioResult(List<PortfolioAsset> selectedAssets, int totalReturn, int totalCost) {
            this.selectedAssets = selectedAssets;
            this.totalReturn = totalReturn;
            this.totalCost = totalCost;
        }

        public List<PortfolioAsset> getSelectedAssets() {
            return selectedAssets;
        }

        public int getTotalReturn() {
            return totalReturn;
        }

        public int getTotalCost() {
            return totalCost;
        }

        @Override
        public String toString() {
            return String.format("Portfolio: %s, Total Cost: $%d, Total Expected Return: $%d", 
                    selectedAssets, totalCost, totalReturn);
        }
    }

    public static PortfolioResult optimizePortfolio(List<PortfolioAsset> assets, int budget) {
        int n = assets.size();
        int[][] dp = new int[n + 1][budget + 1];

        // Fill DP table
        for (int i = 1; i <= n; i++) {
            PortfolioAsset asset = assets.get(i - 1);
            int cost = asset.getCost();
            int val = asset.getExpectedReturn();

            for (int w = 0; w <= budget; w++) {
                if (cost <= w) {
                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - cost] + val);
                } else {
                    dp[i][w] = dp[i - 1][w];
                }
            }
        }

        // Traceback to find selected items
        List<PortfolioAsset> selected = new ArrayList<>();
        int w = budget;
        int totalCost = 0;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                PortfolioAsset asset = assets.get(i - 1);
                selected.add(asset);
                w -= asset.getCost();
                totalCost += asset.getCost();
            }
        }

        Collections.reverse(selected);
        return new PortfolioResult(selected, dp[n][budget], totalCost);
    }
}
