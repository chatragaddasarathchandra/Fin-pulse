package com.finpulse.multiway;

import com.finpulse.model.Transaction;

public class BTree {
    private static class BTreeNode {
        int n; // Number of keys currently stored
        long[] keys; // Transaction IDs
        Transaction[] values; // Transactions
        BTreeNode[] children; // Child pointers
        boolean isLeaf;

        BTreeNode(int T, boolean isLeaf) {
            this.isLeaf = isLeaf;
            this.keys = new long[2 * T - 1];
            this.values = new Transaction[2 * T - 1];
            this.children = new BTreeNode[2 * T];
            this.n = 0;
        }
    }

    private BTreeNode root;
    private final int T; // Minimum degree (defines the range for number of keys)

    public BTree(int T) {
        this.T = T;
        this.root = new BTreeNode(T, true);
    }

    // Search key
    public Transaction search(long key) {
        return searchRec(root, key);
    }

    private Transaction searchRec(BTreeNode node, long key) {
        int i = 0;
        while (i < node.n && key > node.keys[i]) {
            i++;
        }

        if (i < node.n && key == node.keys[i]) {
            return node.values[i];
        }

        if (node.isLeaf) {
            return null;
        }

        return searchRec(node.children[i], key);
    }

    // Insert key
    public void insert(Transaction tx) {
        BTreeNode r = root;
        long key = tx.getTransactionId();

        // If root is full, then tree grows in height
        if (r.n == 2 * T - 1) {
            BTreeNode s = new BTreeNode(T, false);
            root = s;
            s.children[0] = r;
            splitChild(s, 0, r);
            insertNonFull(s, tx);
        } else {
            insertNonFull(r, tx);
        }
    }

    // A utility function to split the child y of node x
    private void splitChild(BTreeNode x, int i, BTreeNode y) {
        // Create a new node which is going to store (T-1) keys of y
        BTreeNode z = new BTreeNode(T, y.isLeaf);
        z.n = T - 1;

        // Copy the last (T-1) keys and values of y to z
        for (int j = 0; j < T - 1; j++) {
            z.keys[j] = y.keys[j + T];
            z.values[j] = y.values[j + T];
        }

        // Copy the last T children of y to z
        if (!y.isLeaf) {
            for (int j = 0; j < T; j++) {
                z.children[j] = y.children[j + T];
            }
        }

        // Reduce the number of keys in y
        y.n = T - 1;

        // Since this node is going to have a new child,
        // create space of new child
        for (int j = x.n; j >= i + 1; j--) {
            x.children[j + 1] = x.children[j];
        }

        // Link the new child to this node
        x.children[i + 1] = z;

        // A key of y will move to this node. Find the location of
        // new key and move all greater keys one space ahead
        for (int j = x.n - 1; j >= i; j--) {
            x.keys[j + 1] = x.keys[j];
            x.values[j + 1] = x.values[j];
        }

        // Copy the middle key of y to this node
        x.keys[i] = y.keys[T - 1];
        x.values[i] = y.values[T - 1];

        // Increment count of keys in this node
        x.n = x.n + 1;
    }

    private void insertNonFull(BTreeNode node, Transaction tx) {
        int i = node.n - 1;
        long key = tx.getTransactionId();

        if (node.isLeaf) {
            // Find the location of new key to be inserted
            // and move all greater keys one space ahead
            while (i >= 0 && node.keys[i] > key) {
                node.keys[i + 1] = node.keys[i];
                node.values[i + 1] = node.values[i];
                i--;
            }

            // Insert the new key at found location
            node.keys[i + 1] = key;
            node.values[i + 1] = tx;
            node.n = node.n + 1;
        } else {
            // Find the child which is going to have the new key
            while (i >= 0 && node.keys[i] > key) {
                i--;
            }

            // See if the found child is full
            if (node.children[i + 1].n == 2 * T - 1) {
                // If the child is full, then split it
                splitChild(node, i + 1, node.children[i + 1]);

                // After split, the middle key of children[i+1] goes up and
                // children[i+1] is splitted into two. See which of the two
                // is going to have the new key
                if (node.keys[i + 1] < key) {
                    i++;
                }
            }
            insertNonFull(node.children[i + 1], tx);
        }
    }
}
