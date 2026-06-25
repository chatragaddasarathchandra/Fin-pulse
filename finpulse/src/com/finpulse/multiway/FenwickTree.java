package com.finpulse.multiway;

public class FenwickTree {
    private double[] tree;
    private int size;

    public FenwickTree(int size) {
        this.size = size;
        this.tree = new double[size + 1]; // 1-indexed internally
    }

    // Add delta to the value at index (0-indexed externally)
    public void update(int index, double delta) {
        int idx = index + 1; // Convert to 1-based index
        while (idx <= size) {
            tree[idx] += delta;
            idx += idx & (-idx); // Move to next node (parent in update path)
        }
    }

    // Query cumulative sum from index 0 to index (0-indexed externally)
    public double query(int index) {
        int idx = index + 1; // Convert to 1-based index
        double sum = 0.0;
        while (idx > 0) {
            sum += tree[idx];
            idx -= idx & (-idx); // Move to parent (in query path)
        }
        return sum;
    }

    // Query sum in range [left, right] (0-indexed externally)
    public double queryRange(int left, int right) {
        if (left > right || left < 0 || right >= size) return 0.0;
        if (left == 0) return query(right);
        return query(right) - query(left - 1);
    }
}
