package com.finpulse.graph;

import java.util.*;

public class KruskalMST {
    private static class DisjointSet {
        private Map<Integer, Integer> parent = new HashMap<>();

        public void makeSet(int i) {
            parent.put(i, i);
        }

        public int find(int i) {
            if (parent.get(i) == i) {
                return i;
            }
            int root = find(parent.get(i));
            parent.put(i, root); // Path compression
            return root;
        }

        public void union(int i, int j) {
            int rootI = find(i);
            int rootJ = find(j);
            if (rootI != rootJ) {
                parent.put(rootI, rootJ);
            }
        }
    }

    public static List<TransactionGraph.Edge> computeMST(TransactionGraph graph) {
        List<TransactionGraph.Edge> mstEdges = new ArrayList<>();
        List<TransactionGraph.Edge> allEdges = graph.getAllEdges();

        // Sort edges by weight (transaction amount or fee/delay cost)
        allEdges.sort(Comparator.comparingDouble(TransactionGraph.Edge::getAmount));

        DisjointSet ds = new DisjointSet();
        for (int account : graph.getAccounts()) {
            ds.makeSet(account);
        }

        for (TransactionGraph.Edge edge : allEdges) {
            int u = edge.getFromAcc();
            int v = edge.getToAcc();

            if (ds.find(u) != ds.find(v)) {
                mstEdges.add(edge);
                ds.union(u, v);
            }
        }

        return mstEdges;
    }
}
