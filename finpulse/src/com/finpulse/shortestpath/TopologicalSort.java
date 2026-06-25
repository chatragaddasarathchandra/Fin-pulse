package com.finpulse.shortestpath;

import com.finpulse.model.SettlementTask;
import java.util.*;

public class TopologicalSort {
    // Sorts the tasks based on their dependencies (represented as adjacency list of task IDs: Task -> dependent tasks)
    // For example: if A -> B, A must run before B. B depends on A.
    // So A has an outgoing edge to B.
    public static List<SettlementTask> scheduleSettlements(List<SettlementTask> tasks, Map<String, List<String>> adjList) {
        // Build in-degrees
        Map<String, Integer> inDegree = new HashMap<>();
        Map<String, SettlementTask> taskMap = new HashMap<>();

        for (SettlementTask task : tasks) {
            inDegree.put(task.getTaskId(), 0);
            taskMap.put(task.getTaskId(), task);
        }

        for (Map.Entry<String, List<String>> entry : adjList.entrySet()) {
            String u = entry.getKey();
            for (String v : entry.getValue()) {
                if (inDegree.containsKey(v)) {
                    inDegree.put(v, inDegree.get(v) + 1);
                }
            }
        }

        // Queue for tasks with in-degree 0
        Queue<String> queue = new LinkedList<>();
        for (Map.Entry<String, Integer> entry : inDegree.entrySet()) {
            if (entry.getValue() == 0) {
                queue.add(entry.getKey());
            }
        }

        List<SettlementTask> orderedTasks = new ArrayList<>();
        while (!queue.isEmpty()) {
            String u = queue.poll();
            if (taskMap.containsKey(u)) {
                orderedTasks.add(taskMap.get(u));
            }

            List<String> neighbors = adjList.getOrDefault(u, Collections.emptyList());
            for (String v : neighbors) {
                if (inDegree.containsKey(v)) {
                    inDegree.put(v, inDegree.get(v) - 1);
                    if (inDegree.get(v) == 0) {
                        queue.add(v);
                    }
                }
            }
        }

        // If the ordered list has fewer tasks than total tasks, there is a circular dependency (deadlock)
        if (orderedTasks.size() < tasks.size()) {
            throw new IllegalStateException("Circular dependency detected in settlement schedule!");
        }

        return orderedTasks;
    }
}
