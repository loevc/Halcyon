package org.loevc.halcyon.leetcode;

public class Q64 {

    class Solution {
        public int minPathSum(int[][] grid) {
            int m = grid.length;
            int n = grid[0].length;
            int[][] dp = new int[m][n];
            for (int i = 0; i < m; ++i) {
                for (int j = 0; j < n; ++j) {
                    if (i == 0 && j == 0) {
                        dp[0][0] = grid[0][0];
                        continue;
                    } else if (i == 0 && j != 0) {
                        dp[i][j] = grid[i][j] + dp[i][j - 1];
                        continue;
                    } else if (j == 0 && i != 0) {
                        dp[i][j] = grid[i][j] + dp[i - 1][j];
                        continue;
                    } else {
                        dp[i][j] = Math.min(dp[i - 1][j], dp[i][j - 1]) + grid[i][j];
                    }
                }
            }
            return dp[m - 1][n - 1];
        }
    }

     public static void main(String[] args) {
     }
}
