package org.kas.demos.Prac.CoderpatQuest.DAY49_29_01;


import java.util.ArrayList;
import java.util.List;

public class Permutation
{
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        // used array to keep track of elements already in the current permutation
        boolean[] used = new boolean[nums.length]; 
        backtrack(nums, new ArrayList<>(), used, result);
        return result;
    }

    private void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
        // Base Case: If the current list size matches the input array, we found a permutation
        if (current.size() == nums.length) {
            result.add(new ArrayList<>(current)); // Add a copy of the list
            return;
        }

        for (int i = 0; i < nums.length; i++) {
            // Skip the element if it's already used in the current path
            if (used[i]) continue;

            // 1. Choose: Add th                                                        e element
            used[i] = true;
            current.add(nums[i]);

            // 2. Explore: Recurse to find the next elements
            backtrack(nums, current, used, result);

            // 3. Un-choose: Backtrack by removing the element for the next branch
            current.remove(current.size() - 1);
            used[i] = false;
        }
    }

    public static void main(String[] args) {
        Permutation sol = new Permutation();
        int[] nums = {1, 2, 3};
        System.out.println(sol.permute(nums));
    }
}
