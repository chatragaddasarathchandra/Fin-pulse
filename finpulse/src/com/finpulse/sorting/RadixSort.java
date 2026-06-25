package com.finpulse.sorting;

import java.util.Arrays;

public class RadixSort {
    // Sorts an array of transaction IDs using Radix Sort (LSD - Least Significant Digit)
    public static void sort(long[] arr) {
        if (arr == null || arr.length < 2) {
            return;
        }

        // Find the maximum number to know number of digits
        long max = getMax(arr);

        // Do counting sort for every digit. Note that instead of passed digit number,
        // exp is passed. exp is 10^i where i is current digit number
        for (long exp = 1; max / exp > 0; exp *= 10) {
            countingSort(arr, exp);
        }
    }

    private static long getMax(long[] arr) {
        long max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    // A function to do counting sort of arr[] according to the digit represented by exp.
    private static void countingSort(long[] arr, long exp) {
        int n = arr.length;
        long[] output = new long[n]; // output array
        int[] count = new int[10];
        Arrays.fill(count, 0);

        // Store count of occurrences in count[]
        for (int i = 0; i < n; i++) {
            int digit = (int) ((arr[i] / exp) % 10);
            count[digit]++;
        }

        // Change count[i] so that count[i] now contains actual
        // position of this digit in output[]
        for (int i = 1; i < 10; i++) {
            count[i] += count[i - 1];
        }

        // Build the output array
        for (int i = n - 1; i >= 0; i--) {
            int digit = (int) ((arr[i] / exp) % 10);
            output[count[digit] - 1] = arr[i];
            count[digit]--;
        }

        // Copy the output array to arr[], so that arr[] now
        // contains sorted numbers according to current digit
        for (int i = 0; i < n; i++) {
            arr[i] = output[i];
        }
    }
}
