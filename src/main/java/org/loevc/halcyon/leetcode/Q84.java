package org.loevc.halcyon.leetcode;

import java.util.Stack;

public class Q84 {

    class Solution {
        public int largestRectangleArea(int[] heights) {
            Stack<Integer> stack = new Stack();
            int n = heights.length;
            int area = 0;
            for (int i = 0; i <= n; ++i) {
                int curHeight = i == n ? 0 : heights[i];
                while (!stack.isEmpty() && curHeight <= heights[stack.peek()]) {
                    int h = stack.pop();
                    int prev = stack.isEmpty() ? -1 : stack.peek();
                    area = Math.max(area, (i - prev - 1) * heights[h]);
                }
                stack.push(i);
            }
            return area;
        }
    }

     public static void main(String[] args) {
        new Q84().new Solution().largestRectangleArea(new int[] { 2, 1, 5, 6, 2, 3 });
     }
}
