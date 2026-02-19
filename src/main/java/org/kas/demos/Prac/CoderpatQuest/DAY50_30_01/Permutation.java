package org.kas.demos.Prac.CoderpatQuest.DAY50_30_01;


import java.util.ArrayList;
import java.util.List;

public class Permutation
{
    List<List<Integer>> permute(int[] nums){
        boolean[] used = new boolean[nums.length];
        List<List<Integer>> res = new ArrayList<>();
        List<Integer> current = new ArrayList<>();

        backtrack(nums, current, used, res);
        return res;
    }
    private void backtrack(int[] nums, List<Integer> current, boolean[] used, List<List<Integer>> result) {
        if(current.size() == nums.length){
            result.add(new ArrayList<>(current));
            return;
        }

        for(int i=0;i<nums.length;i++) {
            if(used[i])
                continue;
            used[i] = true;
            current.add(nums[i]);
            backtrack(nums, current, used, result);
            used[i] = false;
            current.remove(current.size()-1);

        }
    }

    public static void main(String[] args) {
        Permutation sol = new Permutation();
        int[] nums = {1, 2, 3};
        System.out.println(sol.permute(nums));
    }
}
