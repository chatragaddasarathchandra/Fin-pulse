package com.finpulse.shortestpath;

import com.finpulse.graph.TransactionGraph;
import java.util.*;

public class Dijkstra {
    public static class DijkstraResult {
        private List<Integer> path;
        private double totalCost;

        public DijkstraResult(List<Integer> path, double totalCost) {
            this.path = path;
            this.totalCost = totalCost;
        }

        public List<Integer> getPath() {
            return path;
        }

        public double getTotalCost() {
            return totalCost;
        }

        @Override
        public String toString() {
            return String.format("Path: %s, Total Cost: $%.2f", path, totalCost);
        }
    }

    public static DijkstraResult findShortestPath(TransactionGraph graph, int start, int end) {
        if (!graph.getAccounts().contains(start) || !graph.getAccounts().contains(end)) {
            return new DijkstraResult(Collections.emptyList(), Double.MAX_VALUE);
        }

        Map<Integer, Double> distances = new HashMap<>();
        Map<Integer, Integer> parents = new HashMap<>();
        // Priority Queue elements are [accountNumber, distance]
        PriorityQueue<double[]> pq = new PriorityQueue<>(Comparator.comparingDouble(a -> a[1]));

        for (int account : graph.getAccounts()) {
            distances.put(account, Double.MAX_VALUE);
        }

        distances.put(start, 0.0);
        pq.add(new double[]{start, 0.0});
        parents.put(start, null);

        while (!pq.isEmpty()) {
            double[] curr = pq.poll();
            int u = (int) curr[0];
            double distU = curr[1];

            if (distU > distances.get(u)) {
                continue;
            }

            if (u == end) {
                break;
            }

            for (TransactionGraph.Edge edge : graph.getNeighbors(u)) {
                int v = edge.getToAcc();
                double weight = edge.getAmount(); // Transaction amount or fee

                if (distances.get(u) + weight < distances.get(v)) {
                    distances.put(v, distances.get(u) + weight);
                    parents.put(v, u);
                    pq.add(new double[]{v, distances.get(v)});
                }
            }
        }

        double totalCost = distances.get(end);
        if (totalCost == Double.MAX_VALUE) {
            return new DijkstraResult(Collections.emptyList(), Double.MAX_VALUE);
        }

        // Reconstruct path
        List<Integer> path = new ArrayList<>();
        Integer curr = end;
        while (curr != null) {
            path.add(0, curr);
            curr = parents.get(curr);
        }

        return new DijkstraResult(path, totalCost);
    }
}
