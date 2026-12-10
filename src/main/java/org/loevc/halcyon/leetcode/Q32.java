package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class Q32 {

    /**
     * 这个题目实在dp分类中的，但是我这种解法算什么？ 普通解？
     */
    class Solution {
        public int longestValidParentheses(String s) {

            int n = s.length();
            if (n < 2)
                return 0;
            // 如果是这样呢？ 先找到合法的组合，需要一次遍历，用idx标记位置
            Stack<Character> stack = new Stack<>();
            Stack<Integer> numStack = new Stack<>();
            int idx = 0;
            // List<int[]> list = new ArrayList<>();
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < n; ++i) {
                int start = -1;
                char c = s.charAt(i);
                if (c == '(') {
                    stack.push(c);
                    numStack.push(idx);
                } else {
                    if (!stack.isEmpty() && stack.peek() == '(') {
                        stack.pop();
                        start = numStack.pop();
                    }
                }
                idx++;
                if (start == -1)
                    continue;
                list.add(start);
                list.add(idx - 1);
            }
            list.sort(Integer::compareTo);
            // 到这里为止list就是合法的子段了,间隔为1就是连续的合法子串

            int prev = 0;
            int cnt = 0;
            int ans = 0;
            if (!list.isEmpty()) {
                prev = list.get(0);
            }
            for (int i : list) {
                if (i <= prev + 1) {
                    cnt++;
                    prev = i;
                } else {
                    cnt = 1;
                    prev = i;
                }
                ans = Math.max(cnt, ans);
                ;
            }
            return ans;
        }
    }

     public static void main(String[] args) {
//        new Q32().new Solution().longestValidParentheses("()(())");
//        new Q32().new Solution().longestValidParentheses(")(((((()())()()))()(()))(");
        new Q32().new Solution().longestValidParentheses(")(())))(())())");
     }
}
