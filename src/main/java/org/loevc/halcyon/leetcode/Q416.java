package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q416 {

    /**
     * 指数级内存溢出代码，经典反面示例
     */
    /*class Solution {
        public boolean canPartition(int[] nums) {
            int n = nums.length;
            if (n < 2)
                return false;
            // int[] statistic = new int[101];
            // int valid = 0;
            // for (int i = 0; i < n; ++i) {
            //     if (statistic[nums[i]] == 1) {
            //         statistic[nums[i]] = 0;
            //         valid--;
            //     }
            //     statistic[nums[i]]++;
            //     valid++;
            // }
            // nums = new int[valid];
            // n = valid;
            // int idx = 0;
            // for (int i = 0; i < statistic.length; ++i) {
            //     if (statistic[i] == 1) {
            //         nums[idx++] = i;
            //     }
            // }
            List<Integer> left = new ArrayList<>();
            List<Integer> right = new ArrayList<>();
            left.add(nums[0]);
            right.add(nums[1]);
            int[] pre = new int[n];
            pre[1] = nums[0] + nums[1];
            for (int i = 2; i < n; ++i) {
                // for (int j = 0; j < left.size(); ++j) {
                //     if (left.get(j).equals(right.get(j))) {
                //         left.clear();
                //         right.clear();
                //         left.add(0);
                //         right.add(0);
                //         break;
                //     }
                // }
                List<Integer> leftTemp = new ArrayList<>();
                List<Integer> rightTemp = new ArrayList<>();
                for (int j = 0; j < left.size(); ++j) {
                    leftTemp.add(left.get(j) + nums[i]);
                    rightTemp.add(right.get(j));
                    leftTemp.add(left.get(j));
                    rightTemp.add(right.get(j) + nums[i]);
                }
                left = leftTemp;
                right = rightTemp;
                left.add(pre[i - 1]);
                right.add(nums[i]);
                pre[i] = pre[i - 1] + nums[i];
            }
            for (int i = 0; i < left.size(); ++i) {
                if (left.get(i).equals(right.get(i))) {
                    return true;
                }
            }
            return false;
        }
    }*/


    class Solution {
        public boolean canPartition(int[] nums) {
            int sum = 0;
            for (int num : nums) {
                sum += num;
            }
            if ((sum & 1) == 1)
                return false;
            int n = nums.length;
            if (n < 2)
                return false;
            int target = sum / 2;
            boolean[][] dp = new boolean[n][target + 1];
            for (int i = 0; i < n; ++i) {
                for (int j = 0; j <= target; ++j) {
                    if (j == 0) {
                        dp[i][j] = true;
                        continue;
                    }
                    if (i == 0) {
                        if (nums[i] <= target)
                            dp[i][nums[i]] = true;
                        continue;
                    }
                    if (nums[i] <= j) {
                        dp[i][j] = ((nums[i] == j) || (dp[i - 1][j - nums[i]]));
                    }
                    dp[i][j] |= dp[i - 1][j];
                }
            }
            return dp[n - 1][target];
        }
    }

     public static void main(String[] args) {
//        new Q416().new Solution().canPartition(new int[]{1, 5, 11, 5});
//        new Q416().new Solution().canPartition(new int[]{3,3,6,8,16,16,16,18,20});
        new Q416().new Solution().canPartition(new int[]{100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,100,99,97});
     }
}
