package org.loevc.halcyon.leetcode;

public class Q198 {

    class Solution {
        public int rob(int[] nums) {
            int[] dp = new int[nums.length];
            int ans = 0;
            for (int i = 0; i < nums.length; ++i) {
                if (i < 3) {
                    dp[i] = nums[i];
                    if (i == 2)
                        dp[i] += dp[0];
                    ans = Math.max(ans, dp[i]);
                    continue;
                }
                dp[i] = Math.max(dp[i - 2], dp[i - 3]) + nums[i];
                ans = Math.max(ans, dp[i]);
            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
