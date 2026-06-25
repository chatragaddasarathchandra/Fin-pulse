package com.finpulse.graph;

import java.util.*;

public class BFS {
    // Finds the path of account numbers from start to end.
    // Returns an empty list if there's no path.
    public static List<Integer> findSeparationPath(TransactionGraph graph, int start, int end) {
        if (!graph.getAccounts().contains(start) || !graph.getAccounts().contains(end)) {
            return Collections.emptyList();
        }

        Queue<Integer> queue = new LinkedList<>();
        Map<Integer, Integer> parentMap = new HashMap<>();
        Set<Integer> visited = new HashSet<>();

        queue.add(start);
        visited.add(start);
        parentMap.put(start, null);

        boolean found = false;
        while (!queue.isEmpty()) {
            int curr = queue.poll();
            if (curr == end) {
                found = true;
                break;
            }

            for (TransactionGraph.Edge edge : graph.getNeighbors(curr)) {
                int next = edge.getToAcc();
                if (!visited.contains(next)) {
                    visited.add(next);
                    parentMap.put(next, curr);
                    queue.add(next);
                }
            }
        }

        if (!found) {
            return Collections.emptyList();
        }

        // Reconstruct path
        List<Integer> path = new ArrayList<>();
        Integer curr = end;
        while (curr != null) {
            path.add(0, curr);
            curr = parentMap.get(curr);
        }
        return path;
    }
}
