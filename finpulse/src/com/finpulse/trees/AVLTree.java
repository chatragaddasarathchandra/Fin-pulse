package com.finpulse.trees;

import com.finpulse.model.Transaction;
import java.util.ArrayList;
import java.util.List;

public class AVLTree {
    private static class Node {
        Transaction transaction;
        int height;
        Node left, right;

        Node(Transaction transaction) {
            this.transaction = transaction;
            this.height = 1;
            this.left = this.right = null;
        }
    }

    private Node root;

    public AVLTree() {
        this.root = null;
    }

    private int height(Node n) {
        return n == null ? 0 : n.height;
    }

    private int getBalance(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node rightRotate(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // Perform rotation
        x.right = y;
        y.left = T2;

        // Update heights
        y.height = Math.max(height(y.left), height(y.right)) + 1;
        x.height = Math.max(height(x.left), height(x.right)) + 1;

        // Return new root
        return x;
    }

    private Node leftRotate(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // Perform rotation
        y.left = x;
        x.right = T2;

        // Update heights
        x.height = Math.max(height(x.left), height(x.right)) + 1;
        y.height = Math.max(height(y.left), height(y.right)) + 1;

        // Return new root
        return y;
    }

    public void insert(Transaction transaction) {
        root = insertRec(root, transaction);
    }

    private Node insertRec(Node node, Transaction transaction) {
        if (node == null) {
            return new Node(transaction);
        }

        if (transaction.getTransactionId() < node.transaction.getTransactionId()) {
            node.left = insertRec(node.left, transaction);
        } else if (transaction.getTransactionId() > node.transaction.getTransactionId()) {
            node.right = insertRec(node.right, transaction);
        } else {
            // Duplicate transaction ID not allowed
            return node;
        }

        // Update height of this ancestor node
        node.height = 1 + Math.max(height(node.left), height(node.right));

        // Get the balance factor of this ancestor node to check whether it became unbalanced
        int balance = getBalance(node);

        // If this node becomes unbalanced, then there are 4 cases

        // Left Left Case
        if (balance > 1 && transaction.getTransactionId() < node.left.transaction.getTransactionId()) {
            return rightRotate(node);
        }

        // Right Right Case
        if (balance < -1 && transaction.getTransactionId() > node.right.transaction.getTransactionId()) {
            return leftRotate(node);
        }

        // Left Right Case
        if (balance > 1 && transaction.getTransactionId() > node.left.transaction.getTransactionId()) {
            node.left = leftRotate(node.left);
            return rightRotate(node);
        }

        // Right Left Case
        if (balance < -1 && transaction.getTransactionId() < node.right.transaction.getTransactionId()) {
            node.right = rightRotate(node.right);
            return leftRotate(node);
        }

        return node;
    }

    public void delete(long transactionId) {
        root = deleteRec(root, transactionId);
    }

    private Node deleteRec(Node root, long transactionId) {
        if (root == null) {
            return root;
        }

        // Perform standard BST delete
        if (transactionId < root.transaction.getTransactionId()) {
            root.left = deleteRec(root.left, transactionId);
        } else if (transactionId > root.transaction.getTransactionId()) {
            root.right = deleteRec(root.right, transactionId);
        } else {
            // Node to delete found

            // Node with only one child or no child
            if ((root.left == null) || (root.right == null)) {
                Node temp = (root.left != null) ? root.left : root.right;

                // No child case
                if (temp == null) {
                    temp = root;
                    root = null;
                } else { // One child case
                    root = temp; // Copy the contents of the non-empty child
                }
            } else {
                // Node with two children: Get the inorder successor
                Node temp = minValueNode(root.right);

                // Copy the inorder successor's data to this node
                root.transaction = temp.transaction;

                // Delete the inorder successor
                root.right = deleteRec(root.right, temp.transaction.getTransactionId());
            }
        }

        // If the tree had only one node then return
        if (root == null) {
            return root;
        }

        // Update height of the current node
        root.height = Math.max(height(root.left), height(root.right)) + 1;

        // Get the balance factor of this node
        int balance = getBalance(root);

        // If this node becomes unbalanced, then there are 4 cases

        // Left Left Case
        if (balance > 1 && getBalance(root.left) >= 0) {
            return rightRotate(root);
        }

        // Left Right Case
        if (balance > 1 && getBalance(root.left) < 0) {
            root.left = leftRotate(root.left);
            return rightRotate(root);
        }

        // Right Right Case
        if (balance < -1 && getBalance(root.right) <= 0) {
            return leftRotate(root);
        }

        // Right Left Case
        if (balance < -1 && getBalance(root.right) > 0) {
            root.right = rightRotate(root.right);
            return leftRotate(root);
        }

        return root;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    public Transaction search(long transactionId) {
        Node node = searchRec(root, transactionId);
        return node == null ? null : node.transaction;
    }

    private Node searchRec(Node node, long transactionId) {
        if (node == null || node.transaction.getTransactionId() == transactionId) {
            return node;
        }
        if (transactionId < node.transaction.getTransactionId()) {
            return searchRec(node.left, transactionId);
        }
        return searchRec(node.right, transactionId);
    }

    public List<Transaction> getInorderList() {
        List<Transaction> list = new ArrayList<>();
        inorderRec(root, list);
        return list;
    }

    private void inorderRec(Node root, List<Transaction> list) {
        if (root != null) {
            inorderRec(root.left, list);
            list.add(root.transaction);
            inorderRec(root.right, list);
        }
    }
}
