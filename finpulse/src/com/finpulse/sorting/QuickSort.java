package com.finpulse.sorting;

import com.finpulse.model.Account;
import java.util.List;

public class QuickSort {
    public static void sort(List<Account> accounts) {
        if (accounts == null || accounts.size() < 2) {
            return;
        }
        quickSort(accounts, 0, accounts.size() - 1);
    }

    private static void quickSort(List<Account> accounts, int low, int high) {
        if (low < high) {
            int pi = partition(accounts, low, high);
            quickSort(accounts, low, pi - 1);
            quickSort(accounts, pi + 1, high);
        }
    }

    private static int partition(List<Account> accounts, int low, int high) {
        // Pivot chosen as the last element
        Account pivot = accounts.get(high);
        int i = (low - 1);

        for (int j = low; j < high; j++) {
            // Sort by credit score in descending order (highest score first)
            if (accounts.get(j).getCreditScore() >= pivot.getCreditScore()) {
                i++;
                // Swap
                Account temp = accounts.get(i);
                accounts.set(i, accounts.get(j));
                accounts.set(j, temp);
            }
        }

        // Swap the pivot element with the element at i+1
        Account temp = accounts.get(i + 1);
        accounts.set(i + 1, accounts.get(high));
        accounts.set(high, temp);

        return i + 1;
    }
}
