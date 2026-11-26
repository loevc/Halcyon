package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q131 {

    class Solution {
        private List<List<String>> ans = new ArrayList();

        public List<List<String>> partition(String s) {
            char[] chars = s.toCharArray();
            dfs(chars, 0, new ArrayList());
            return ans;

        }

        private void dfs(char[] chars, int start, List<String> list) {
            if (start == chars.length) {
                ans.add(new ArrayList(list));
                return;
            }
            for (int i = start; i < chars.length; ++i) {
                if (judge(chars, start, i)) {
                    list.add(new String(chars, start, i - start + 1));
                    dfs(chars, i + 1, list);
                    list.remove(list.size() - 1);
                }
            }
        }

        private boolean judge(char[] chars, int left, int right) {
            if (right == left)
                return true;
            while (left < right) {
                if (chars[left++] == chars[right--]) {
                    continue;
                }
                return false;
            }
            return true;
        }
    }

     public static void main(String[] args) {
     }
}
