package org.loevc.halcyon.leetcode;

public class Q45 {

    class Solution {
        public int jump(int[] nums) {
            int cnt = 0;
            int end = 0;
            int maxLocation = 0;
            int start = 0;
            while (end < nums.length - 1) {
                for (int i = start; i <= end; ++i) {
                    maxLocation = Math.max(maxLocation, nums[i] + i);
                }
                ++cnt;
                start = end + 1;
                end = maxLocation;
            }
            return cnt;
        }
    }

     public static void main(String[] args) {
     }
}
