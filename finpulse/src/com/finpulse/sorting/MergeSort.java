package com.finpulse.sorting;

import com.finpulse.model.Transaction;
import java.util.*;

public class MergeSort {
    public static void sort(List<Transaction> list) {
        if (list == null || list.size() < 2) {
            return;
        }
        mergeSort(list, 0, list.size() - 1);
    }

    private static void mergeSort(List<Transaction> list, int left, int right) {
        if (left < right) {
            int mid = left + (right - left) / 2;
            mergeSort(list, left, mid);
            mergeSort(list, mid + 1, right);
            merge(list, left, mid, right);
        }
    }

    private static void merge(List<Transaction> list, int left, int mid, int right) {
        List<Transaction> temp = new ArrayList<>(right - left + 1);

        int i = left;
        int j = mid + 1;

        while (i <= mid && j <= right) {
            // Sort by timestamp (ascending). If timestamps are equal, the order is preserved (stable sort)
            if (list.get(i).getTimestamp() <= list.get(j).getTimestamp()) {
                temp.add(list.get(i++));
            } else {
                temp.add(list.get(j++));
            }
        }

        while (i <= mid) {
            temp.add(list.get(i++));
        }

        while (j <= right) {
            temp.add(list.get(j++));
        }

        for (int k = 0; k < temp.size(); k++) {
            list.set(left + k, temp.get(k));
        }
    }
}
