package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q17 {

    class Solution {

        private char[][] numbers = {
                {},
                {},
                { 'a', 'b', 'c' },
                { 'd', 'e', 'f' },
                { 'g', 'h', 'i' },
                { 'j', 'k', 'l' },
                { 'm', 'n', 'o' },
                { 'p', 'q', 'r', 's' },
                { 't', 'u', 'v' },
                { 'w', 'x', 'y', 'z' }
        };
        private List<String> ans = new ArrayList<>();

        private int depth = 0;

        public List<String> letterCombinations(String digits) {
            char[] chars = digits.toCharArray();
            dfs(chars, new ArrayList());
            return ans;
        }

        private void dfs(char[] chars, List<Character> path) {
            if (path.size() == chars.length) {
                StringBuilder sb = new StringBuilder();
                for (char c : path) {
                    sb.append(c);
                }
                ans.add(sb.toString());
                return;
            }
            char[] cs = numbers[chars[depth++] - '0'];
            for (int i = 0; i < cs.length; ++i) {
                path.add(cs[i]);
                dfs(chars, path);
                path.remove(path.size() - 1);
            }
            depth--;
        }
    }

     public static void main(String[] args) {
        new Q17().new Solution().letterCombinations("23");
     }
}
