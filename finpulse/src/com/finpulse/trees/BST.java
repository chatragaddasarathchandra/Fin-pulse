package com.finpulse.trees;

import com.finpulse.model.Account;
import java.util.ArrayList;
import java.util.List;

public class BST {
    private static class Node {
        Account account;
        Node left, right;

        Node(Account account) {
            this.account = account;
            this.left = this.right = null;
        }
    }

    private Node root;

    public BST() {
        this.root = null;
    }

    // Insert account
    public void insert(Account account) {
        root = insertRec(root, account);
    }

    private Node insertRec(Node root, Account account) {
        if (root == null) {
            return new Node(account);
        }
        if (account.getAccountNumber() < root.account.getAccountNumber()) {
            root.left = insertRec(root.left, account);
        } else if (account.getAccountNumber() > root.account.getAccountNumber()) {
            root.right = insertRec(root.right, account);
        }
        // Duplicate account number, do not insert
        return root;
    }

    // Search account
    public Account search(int accountNumber) {
        Node node = searchRec(root, accountNumber);
        return node == null ? null : node.account;
    }

    private Node searchRec(Node root, int accountNumber) {
        if (root == null || root.account.getAccountNumber() == accountNumber) {
            return root;
        }
        if (accountNumber < root.account.getAccountNumber()) {
            return searchRec(root.left, accountNumber);
        }
        return searchRec(root.right, accountNumber);
    }

    // Delete account
    public void delete(int accountNumber) {
        root = deleteRec(root, accountNumber);
    }

    private Node deleteRec(Node root, int accountNumber) {
        if (root == null) {
            return null;
        }

        if (accountNumber < root.account.getAccountNumber()) {
            root.left = deleteRec(root.left, accountNumber);
        } else if (accountNumber > root.account.getAccountNumber()) {
            root.right = deleteRec(root.right, accountNumber);
        } else {
            // Node to delete found

            // Case 1: Node with only one child or no child
            if (root.left == null) {
                return root.right;
            } else if (root.right == null) {
                return root.left;
            }

            // Case 2: Node with two children. Get inorder successor (smallest in the right subtree)
            root.account = minValueNode(root.right).account;

            // Delete the inorder successor
            root.right = deleteRec(root.right, root.account.getAccountNumber());
        }
        return root;
    }

    private Node minValueNode(Node root) {
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }

    // Inorder Traversal to generate sorted financial account reports
    public List<Account> getInorderList() {
        List<Account> list = new ArrayList<>();
        inorderRec(root, list);
        return list;
    }

    private void inorderRec(Node root, List<Account> list) {
        if (root != null) {
            inorderRec(root.left, list);
            list.add(root.account);
            inorderRec(root.right, list);
        }
    }
}
