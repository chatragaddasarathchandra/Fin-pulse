package com.finpulse.sorting;

import com.finpulse.model.Alert;
import java.util.List;

public class HeapSort {
    // Sorts alerts in descending order of risk score (highest risk first) using a min-heap structure
    public static void sort(List<Alert> alerts) {
        int n = alerts.size();

        // Build min-heap (rearrange list)
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(alerts, n, i);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {
            // Move current root (minimum value) to end
            Alert temp = alerts.get(0);
            alerts.set(0, alerts.get(i));
            alerts.set(i, temp);

            // call min heapify on the reduced heap
            heapify(alerts, i, 0);
        }
    }

    // Min-heapify a subtree rooted with node i which is an index in list. n is size of heap
    private static void heapify(List<Alert> list, int n, int i) {
        int smallest = i; // Initialize smallest as root
        int l = 2 * i + 1; // left = 2*i + 1
        int r = 2 * i + 2; // right = 2*i + 2

        // If left child is smaller than root
        if (l < n && list.get(l).getRiskScore() < list.get(smallest).getRiskScore()) {
            smallest = l;
        }

        // If right child is smaller than smallest so far
        if (r < n && list.get(r).getRiskScore() < list.get(smallest).getRiskScore()) {
            smallest = r;
        }

        // If smallest is not root
        if (smallest != i) {
            Alert swap = list.get(i);
            list.set(i, list.get(smallest));
            list.set(smallest, swap);

            // Recursively heapify the affected sub-tree
            heapify(list, n, smallest);
        }
    }
}
