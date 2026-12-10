package org.loevc.halcyon.leetcode;

public class Q72 {

    /**
     * 并不能理解，为什么按照这样的操作，就可以正确的描述该问题呢？
     * 如果理解近两个题目呢？ 1143 和 72
     * 感觉是按着答案去反证呢，为什么不是从题目出发，证明答案呢？
     * dp 学习还是有问题
     */
    class Solution {
        public int minDistance(String word1, String word2) {
            int m = word1.length();
            int n = word2.length();
            int len = Math.max(m, n);
            int[][] dp = new int[m + 1][n + 1];
            for (int i = 0; i <= m; ++i) {
                dp[i][0] = i;
            }
            for (int i = 0; i <= n; ++i) {
                dp[0][i] = i;
            }
            for (int i = 0; i < m; ++i) {
                for (int j = 0; j < n; ++j) {
                    if (word1.charAt(i) == word2.charAt(j)) {
                        dp[i + 1][j + 1] = dp[i][j];
                    } else {
                        dp[i + 1][j + 1] = Math.min(Math.min(dp[i + 1][j], dp[i][j + 1]), dp[i][j]) + 1;
                    }
                }
            }
            return dp[m][n];
        }
    }

     public static void main(String[] args) {
     }
}
