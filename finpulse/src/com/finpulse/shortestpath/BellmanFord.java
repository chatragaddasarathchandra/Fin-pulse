package com.finpulse.shortestpath;

import com.finpulse.graph.TransactionGraph;
import java.util.*;

public class BellmanFord {
    public static class ArbitrageOpportunity {
        private boolean exists;
        private List<Integer> cycle; // The path showing the arbitrage loop

        public ArbitrageOpportunity(boolean exists, List<Integer> cycle) {
            this.exists = exists;
            this.cycle = cycle;
        }

        public boolean exists() {
            return exists;
        }

        public List<Integer> getCycle() {
            return cycle;
        }

        @Override
        public String toString() {
            if (!exists) {
                return "No Arbitrage / Negative cycle detected.";
            }
            return "Arbitrage Opportunity Detected! Cycle: " + cycle;
        }
    }

    public static ArbitrageOpportunity detectArbitrage(TransactionGraph graph, int startAccount) {
        Set<Integer> accounts = graph.getAccounts();
        int V = accounts.size();
        if (V == 0) {
            return new ArbitrageOpportunity(false, Collections.emptyList());
        }

        // Map account numbers to 0-based indices for ease of algorithm
        List<Integer> accountList = new ArrayList<>(accounts);
        Map<Integer, Integer> toIdx = new HashMap<>();
        Map<Integer, Integer> toAcc = new HashMap<>();
        for (int i = 0; i < V; i++) {
            int acc = accountList.get(i);
            toIdx.put(acc, i);
            toAcc.put(i, acc);
        }

        double[] dist = new double[V];
        int[] parent = new int[V];
        Arrays.fill(dist, Double.MAX_VALUE);
        Arrays.fill(parent, -1);

        if (toIdx.containsKey(startAccount)) {
            dist[toIdx.get(startAccount)] = 0;
        } else {
            dist[0] = 0; // fallback
        }

        List<TransactionGraph.Edge> allEdges = graph.getAllEdges();

        // Relax edges V-1 times
        for (int i = 1; i < V; i++) {
            for (TransactionGraph.Edge edge : allEdges) {
                if (!toIdx.containsKey(edge.getFromAcc()) || !toIdx.containsKey(edge.getToAcc())) {
                    continue;
                }
                int u = toIdx.get(edge.getFromAcc());
                int v = toIdx.get(edge.getToAcc());
                double weight = edge.getAmount();

                if (dist[u] != Double.MAX_VALUE && dist[u] + weight < dist[v]) {
                    dist[v] = dist[u] + weight;
                    parent[v] = u;
                }
            }
        }

        // Check for negative-weight cycles (Arbitrage loops)
        for (TransactionGraph.Edge edge : allEdges) {
            if (!toIdx.containsKey(edge.getFromAcc()) || !toIdx.containsKey(edge.getToAcc())) {
                continue;
            }
            int u = toIdx.get(edge.getFromAcc());
            int v = toIdx.get(edge.getToAcc());
            double weight = edge.getAmount();

            if (dist[u] != Double.MAX_VALUE && dist[u] + weight < dist[v]) {
                // Negative cycle detected! Let's reconstruct it.
                // To find a node that is guaranteed to be in the cycle, 
                // we backtrack from v V times.
                int cycleNode = v;
                for (int i = 0; i < V; i++) {
                    cycleNode = parent[cycleNode];
                }

                // Reconstruct the cycle
                List<Integer> cycle = new ArrayList<>();
                int curr = cycleNode;
                while (true) {
                    cycle.add(toAcc.get(curr));
                    if (curr == cycleNode && cycle.size() > 1) {
                        break;
                    }
                    curr = parent[curr];
                }
                Collections.reverse(cycle);
                return new ArbitrageOpportunity(true, cycle);
            }
        }

        return new ArbitrageOpportunity(false, Collections.emptyList());
    }
}
