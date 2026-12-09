package org.loevc.halcyon.leetcode;

import java.util.Arrays;

public class Q300 {

    class Solution {
        public int lengthOfLIS(int[] nums) {
            int[] dp = new int[nums.length + 1];
            Arrays.fill(dp, 1);
            int ans = 1;
            for (int i = 0; i < nums.length; ++i) {
                int cnt = 0;
                for (int j = 0; j < i; ++j) {
                    if (nums[j] < nums[i]) {
                        cnt = Math.max(dp[j + 1], cnt);
                    }
                }
                dp[i + 1] += cnt;
                ans = Math.max(dp[i + 1], ans);
            }
            return ans;
        }
    }

     public static void main(String[] args) {
//        new Q300().new Solution().lengthOfLIS(new int[]{10, 9, 2, 5, 3, 7, 101, 18});
        new Q300().new Solution().lengthOfLIS(new int[]{1,3,6,7,9,4,10,5,6});
     }
}
