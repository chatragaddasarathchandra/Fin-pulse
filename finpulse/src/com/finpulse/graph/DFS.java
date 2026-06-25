package com.finpulse.graph;

import java.util.*;

public class DFS {
    // Detects and returns all cycles (suspicious transfer loops) in the network.
    public static List<List<Integer>> detectSuspiciousLoops(TransactionGraph graph) {
        List<List<Integer>> cycles = new ArrayList<>();
        Set<Integer> visited = new HashSet<>();
        Set<Integer> recStack = new HashSet<>();
        List<Integer> currentPath = new ArrayList<>();

        for (int node : graph.getAccounts()) {
            if (!visited.contains(node)) {
                dfsFindCycles(node, graph, visited, recStack, currentPath, cycles);
            }
        }
        return cycles;
    }

    private static void dfsFindCycles(int node, TransactionGraph graph, Set<Integer> visited,
                                      Set<Integer> recStack, List<Integer> currentPath,
                                      List<List<Integer>> cycles) {
        visited.add(node);
        recStack.add(node);
        currentPath.add(node);

        for (TransactionGraph.Edge edge : graph.getNeighbors(node)) {
            int neighbor = edge.getToAcc();
            if (recStack.contains(neighbor)) {
                // Cycle detected! Reconstruct the loop path.
                List<Integer> cycle = new ArrayList<>();
                int startIdx = currentPath.indexOf(neighbor);
                if (startIdx != -1) {
                    for (int i = startIdx; i < currentPath.size(); i++) {
                        cycle.add(currentPath.get(i));
                    }
                    cycle.add(neighbor); // Close the cycle in display
                    cycles.add(cycle);
                }
            } else if (!visited.contains(neighbor)) {
                dfsFindCycles(neighbor, graph, visited, recStack, currentPath, cycles);
            }
        }

        recStack.remove(node);
        currentPath.remove(currentPath.size() - 1);
    }
}
