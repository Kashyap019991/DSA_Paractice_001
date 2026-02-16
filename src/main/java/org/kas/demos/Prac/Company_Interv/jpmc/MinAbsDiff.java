package org.kas.demos.Prac.Company_Interv.jpmc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class MinAbsDiff {
    public List<List<Integer>> minimumAbsDifference(int[] arr) {
        // Step 1: Sort the array to find closest elements
        Arrays.sort(arr);
        
        int minDiff = Integer.MAX_VALUE;
        List<List<Integer>> result = new ArrayList<>();
        
        // Step 2: Single pass to find min difference and collect pairs
        for (int i = 0; i < arr.length - 1; i++) {
            int currentDiff = arr[i + 1] - arr[i];
            
            if (currentDiff < minDiff) {
                // Found a new smaller difference, clear previous results
                minDiff = currentDiff;
                result.clear();
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            } else if (currentDiff == minDiff) {
                // Matches the current minimum difference, add to existing list
                result.add(Arrays.asList(arr[i], arr[i + 1]));
            }
        }
        
        return result;
    }
}