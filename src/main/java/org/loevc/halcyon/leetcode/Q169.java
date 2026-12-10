package org.loevc.halcyon.leetcode;

public class Q169 {

    class Solution {
        public int majorityElement(int[] nums) {
            int cnt = 0;
            int ans = 0;
            for (int num : nums) {
                if (cnt == 0) {
                    ans = num;
                    ++cnt;
                } else {
                    if (ans == num) {
                        cnt++;
                    } else {
                        cnt--;
                    }
                }
            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
