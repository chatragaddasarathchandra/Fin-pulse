package com.finpulse.multiway;

public class SegmentTree {
    private double[] tree;
    private int n;

    public SegmentTree(double[] arr) {
        if (arr.length > 0) {
            this.n = arr.length;
            this.tree = new double[4 * n];
            buildTree(arr, 0, 0, n - 1);
        } else {
            this.n = 0;
            this.tree = new double[0];
        }
    }

    private void buildTree(double[] arr, int treeIndex, int start, int end) {
        if (start == end) {
            tree[treeIndex] = arr[start];
            return;
        }
        int mid = start + (end - start) / 2;
        int leftChild = 2 * treeIndex + 1;
        int rightChild = 2 * treeIndex + 2;

        buildTree(arr, leftChild, start, mid);
        buildTree(arr, rightChild, mid + 1, end);

        tree[treeIndex] = tree[leftChild] + tree[rightChild];
    }

    public void update(int index, double val) {
        if (n == 0 || index < 0 || index >= n) return;
        updateRec(0, 0, n - 1, index, val);
    }

    private void updateRec(int treeIndex, int start, int end, int index, double val) {
        if (start == end) {
            tree[treeIndex] = val;
            return;
        }
        int mid = start + (end - start) / 2;
        int leftChild = 2 * treeIndex + 1;
        int rightChild = 2 * treeIndex + 2;

        if (index <= mid) {
            updateRec(leftChild, start, mid, index, val);
        } else {
            updateRec(rightChild, mid + 1, end, index, val);
        }

        tree[treeIndex] = tree[leftChild] + tree[rightChild];
    }

    public double query(int l, int r) {
        if (n == 0 || l > r || l < 0 || r >= n) return 0.0;
        return queryRec(0, 0, n - 1, l, r);
    }

    private double queryRec(int treeIndex, int start, int end, int l, int r) {
        if (l <= start && end <= r) {
            return tree[treeIndex];
        }
        int mid = start + (end - start) / 2;
        int leftChild = 2 * treeIndex + 1;
        int rightChild = 2 * treeIndex + 2;

        double sum = 0.0;
        if (l <= mid) {
            sum += queryRec(leftChild, start, mid, l, r);
        }
        if (r > mid) {
            sum += queryRec(rightChild, mid + 1, end, l, r);
        }

        return sum;
    }
}
