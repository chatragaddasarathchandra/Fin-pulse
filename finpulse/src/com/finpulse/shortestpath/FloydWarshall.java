package com.finpulse.shortestpath;

import com.finpulse.graph.TransactionGraph;
import java.util.*;

public class FloydWarshall {
    public static class FloydWarshallResult {
        private double[][] distMatrix;
        private List<Integer> accounts;
        private Map<Integer, Integer> accountToIdx;

        public FloydWarshallResult(double[][] distMatrix, List<Integer> accounts, Map<Integer, Integer> accountToIdx) {
            this.distMatrix = distMatrix;
            this.accounts = accounts;
            this.accountToIdx = accountToIdx;
        }

        public double getShortestPathCost(int fromAcc, int toAcc) {
            if (!accountToIdx.containsKey(fromAcc) || !accountToIdx.containsKey(toAcc)) {
                return Double.MAX_VALUE;
            }
            return distMatrix[accountToIdx.get(fromAcc)][accountToIdx.get(toAcc)];
        }

        public void printMatrix() {
            System.out.println("--- All-Pairs Transaction Cost Matrix (Floyd-Warshall) ---");
            System.out.print("Account\t");
            for (int acc : accounts) {
                System.out.print(acc + "\t");
            }
            System.out.println();

            for (int i = 0; i < accounts.size(); i++) {
                System.out.print(accounts.get(i) + "\t");
                for (int j = 0; j < accounts.size(); j++) {
                    double val = distMatrix[i][j];
                    if (val == Double.MAX_VALUE) {
                        System.out.print("INF\t");
                    } else {
                        System.out.format("%.2f\t", val);
                    }
                }
                System.out.println();
            }
        }
    }

    public static FloydWarshallResult computeAllPairs(TransactionGraph graph) {
        List<Integer> accounts = new ArrayList<>(graph.getAccounts());
        int V = accounts.size();

        Map<Integer, Integer> accountToIdx = new HashMap<>();
        for (int i = 0; i < V; i++) {
            accountToIdx.put(accounts.get(i), i);
        }

        double[][] dist = new double[V][V];
        for (int i = 0; i < V; i++) {
            Arrays.fill(dist[i], Double.MAX_VALUE);
            dist[i][i] = 0.0;
        }

        // Initialize with graph edges
        for (int acc : accounts) {
            int u = accountToIdx.get(acc);
            for (TransactionGraph.Edge edge : graph.getNeighbors(acc)) {
                int v = accountToIdx.get(edge.getToAcc());
                dist[u][v] = Math.min(dist[u][v], edge.getAmount());
            }
        }

        // Floyd-Warshall DP updates
        for (int k = 0; k < V; k++) {
            for (int i = 0; i < V; i++) {
                for (int j = 0; j < V; j++) {
                    if (dist[i][k] != Double.MAX_VALUE && dist[k][j] != Double.MAX_VALUE) {
                        if (dist[i][k] + dist[k][j] < dist[i][j]) {
                            dist[i][j] = dist[i][k] + dist[k][j];
                        }
                    }
                }
            }
        }

        return new FloydWarshallResult(dist, accounts, accountToIdx);
    }
}
