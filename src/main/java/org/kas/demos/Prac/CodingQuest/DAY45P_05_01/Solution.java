package org.kas.demos.Prac.CodingQuest.DAY45P_05_01;

class Solution {
    public int numSubarrayProductLessThanK(int[] nums, int k) {
        if (k <= 1) return 0;

        int count = 0;
        int product = 1;
        int left = 0;

        for (int right = 0; right < nums.length; right++) {
            product *= nums[right];

            // Shrink the window from the left if the product exceeds k
            while (product >= k && left <= right) {
                product /= nums[left];
                left++;
            }

            // The number of subarrays ending at 'right' is the window size
            count += (right - left + 1);
        }

        return count;
    }

    public static void main(String[] args) {
        int[] nums = {10,5,2,6};
        int k = 100;

        Solution s = new Solution();
        System.out.println(s.numSubarrayProductLessThanK(nums,k));
    }
}