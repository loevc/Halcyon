package org.loevc.halcyon.leetcode;

public class Q287 {

    class Solution {
        public int findDuplicate(int[] nums) {
            int n = nums.length;
            int[] state = new int[n + 1];
            for (int num : nums) {
                if (state[num] > 0)
                    return num;
                state[num]++;
            }
            return -1;
        }
    }

     public static void main(String[] args) {
     }
}
