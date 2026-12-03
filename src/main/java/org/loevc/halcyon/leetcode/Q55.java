package org.loevc.halcyon.leetcode;

public class Q55 {

    class Solution {
        public boolean canJump(int[] nums) {
            // 只要能越过0
            // 计算当前能达到的最远位置，是否覆盖过了0，遍历一次
            int maxLocation = nums[0];
            for (int i = 1; i < nums.length; ++i) {
                if (maxLocation < i)
                    return false;
                maxLocation = Math.max(maxLocation, i + nums[i]);
            }
            if (maxLocation >= nums.length - 1)
                return true;
            return false;
        }
    }

     public static void main(String[] args) {
     }
}
