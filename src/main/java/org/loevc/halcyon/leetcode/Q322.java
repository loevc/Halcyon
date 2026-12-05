package org.loevc.halcyon.leetcode;

public class Q322 {

    class Solution {
        public int coinChange(int[] coins, int amount) {
            int[] dp = new int[amount + 1];
            dp[0] = 0;
            for (int i = 1; i <= amount; ++i) {
                dp[i] = -1;
                for (int c : coins) {
                    if (i < c)
                        continue;
                    if (dp[i] == -1) {
                        if (dp[i - c] != -1)
                            dp[i] = dp[i - c] + 1;
                        continue;
                    }
                    if (dp[i - c] == -1) {
                        continue;
                    }
                    dp[i] = Math.min(dp[i], dp[i - c] + 1);
                }
            }
            return dp[amount];
        }
    }

     public static void main(String[] args) {
     }
}
