package com.finpulse.graph;

import java.util.*;

public class TransactionGraph {
    public static class Edge {
        private int fromAcc;
        private int toAcc;
        private double amount; // weight

        public Edge(int fromAcc, int toAcc, double amount) {
            this.fromAcc = fromAcc;
            this.toAcc = toAcc;
            this.amount = amount;
        }

        public int getFromAcc() {
            return fromAcc;
        }

        public int getToAcc() {
            return toAcc;
        }

        public double getAmount() {
            return amount;
        }

        @Override
        public String toString() {
            return String.format("%d -> %d ($%.2f)", fromAcc, toAcc, amount);
        }
    }

    private Map<Integer, List<Edge>> adjList;

    public TransactionGraph() {
        this.adjList = new HashMap<>();
    }

    public void addAccount(int accountNumber) {
        adjList.putIfAbsent(accountNumber, new ArrayList<>());
    }

    public void addTransaction(int fromAcc, int toAcc, double amount) {
        addAccount(fromAcc);
        addAccount(toAcc);
        adjList.get(fromAcc).add(new Edge(fromAcc, toAcc, amount));
    }

    public List<Edge> getNeighbors(int accountNumber) {
        return adjList.getOrDefault(accountNumber, Collections.emptyList());
    }

    public Set<Integer> getAccounts() {
        return adjList.keySet();
    }

    public List<Edge> getAllEdges() {
        List<Edge> allEdges = new ArrayList<>();
        for (List<Edge> edges : adjList.values()) {
            allEdges.addAll(edges);
        }
        return allEdges;
    }

    public int getVertexCount() {
        return adjList.size();
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transaction Network Graph:\n");
        for (Map.Entry<Integer, List<Edge>> entry : adjList.entrySet()) {
            sb.append("  Account ").append(entry.getKey()).append(" -> ");
            if (entry.getValue().isEmpty()) {
                sb.append("[No Outgoing Transactions]");
            } else {
                sb.append(entry.getValue());
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
