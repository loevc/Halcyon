package org.loevc.halcyon.leetcode;

import java.util.Stack;

public class Q739 {

    class Solution {
        public int[] dailyTemperatures(int[] temperatures) {
            int n = temperatures.length;
            int[] ans = new int[n];
            Stack<Integer> stack = new Stack();
            for (int i = n - 1; i >= 0; --i) {
                if (stack.isEmpty()) {
                    ans[i] = 0;
                    stack.push(i);
                    continue;
                }
                while (!stack.isEmpty()) {
                    if (temperatures[i] >= temperatures[stack.peek()]) {
                        stack.pop();
                        continue;
                    }
                    break;
                }
                if (stack.isEmpty()) {
                    ans[i] = 0;
                    stack.push(i);
                } else {
                    ans[i] = stack.peek() - i;
                    stack.push(i);
                }

            }
            return ans;
        }
    }

     public static void main(String[] args) {
        new Q739().new Solution().dailyTemperatures(new int[] { 73, 74, 75, 71, 69, 72, 76, 73 });
     }
}
