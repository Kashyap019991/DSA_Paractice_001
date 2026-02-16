package org.kas.demos.Prac.Company_Interv.jpmc;

import java.util.Arrays;

public class MinDifferencePairs {
    public static void printMinDiffPairs(int[] arr) {
        if (arr == null || arr.length < 2) return;

        // 1. Sort the array
        Arrays.sort(arr);

        // 2. Find the minimum absolute difference
        int minDiff = Integer.MAX_VALUE;
        for (int i = 0; i < arr.length - 1; i++) {
            int diff = arr[i + 1] - arr[i];
            if (diff < minDiff) {
                minDiff = diff;
            }
        }

        // 3. Print all pairs that have this minimum difference
        System.out.println("Minimum Difference: " + minDiff);
        System.out.print("Pairs: ");
        for (int i = 0; i < arr.length - 1; i++) {
            if (arr[i + 1] - arr[i] == minDiff) {
                System.out.print("(" + arr[i] + ", " + arr[i + 1] + ") ");
            }
        }
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 1, 3};
        printMinDiffPairs(arr); 
        // Output: Minimum Difference: 1
        // Pairs: (1, 2) (2, 3) (3, 4)
    }
}
