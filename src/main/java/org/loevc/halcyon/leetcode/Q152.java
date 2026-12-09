package org.loevc.halcyon.leetcode;

public class Q152 {

    class Solution {
        public int maxProduct(int[] nums) {
            int[] minDp = new int[nums.length];
            int[] maxDp = new int[nums.length];
            int ans = nums[0];
            minDp[0] = nums[0];
            maxDp[0] = nums[0];
            for (int i = 1; i < nums.length; ++i) {
                minDp[i] = Math.min(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]);
                minDp[i] = Math.min(nums[i], minDp[i]);
                maxDp[i] = Math.max(maxDp[i - 1] * nums[i], minDp[i - 1] * nums[i]);
                maxDp[i] = Math.max(nums[i], maxDp[i]);
                ans = Math.max(ans, maxDp[i]);
            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
