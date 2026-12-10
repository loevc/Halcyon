package org.loevc.halcyon.leetcode;

public class Q5 {

    class Solution {
        public String longestPalindrome(String s) {
            int n = s.length();
            boolean[][] dp = new boolean[n][n];
            int start = 0;
            int end = 0;
            for (int i = 0; i < n; ++i) {
                dp[i][i] = true;
            }
            for (int i = 0; i < n - 1; ++i) {
                if (s.charAt(i) == s.charAt(i + 1)) {
                    dp[i][i + 1] = true;
                    start = i;
                    end = i + 1;
                } else {
                    dp[i][i + 1] = false;
                }
            }

            // 以上是长度为1和2 的情况，下面是长度为 3-n的情况
            for (int i = 2; i < n; ++i) {
                for (int j = 0; j + i < n; ++j) {
                    dp[j][j + i] = (s.charAt(j) == s.charAt(j + i)) && dp[j + 1][j + i - 1];
                    if (dp[j][j + i]) {
                        start = j;
                        end = j + i;
                    }
                }
            }
            return s.substring(start, end + 1);
        }
    }

     public static void main(String[] args) {
//        new Q5().new Solution().longestPalindrome("babad");
        new Q5().new Solution().longestPalindrome("aba");
     }
}
