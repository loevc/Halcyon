package org.loevc.halcyon.leetcode;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Q139 {

    /**
     * 这个题目理解的还不是不够清晰呢，感觉下次见到就不会了
     */
    class Solution {
        public boolean wordBreak(String s, List<String> wordDict) {
            boolean[] dp = new boolean[s.length() + 1];
            dp[0] = true;
            Set<String> sets = new HashSet<>(wordDict);
            for (int i = 1; i <= s.length(); ++i) {
                for (int j = 0; j < i; ++j) {
                    if (dp[j] && sets.contains(s.substring(j, i))) {
                        dp[i] |= true;
                        break;
                    }

                }
            }
            return dp[s.length()];
        }
    }

     public static void main(String[] args) {
     }
}
