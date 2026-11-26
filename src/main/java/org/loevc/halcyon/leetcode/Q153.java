package org.loevc.halcyon.leetcode;

public class Q153 {

    class Solution {
        public int findMin(int[] nums) {
            int left = 0;
            int right = nums.length - 1;
            int mid = left + (right - left) / 2;
            while (left < right) {
                // 边界情况测试了多次，才写出来，怎么一次性就能预知操作呢？
                if (nums[mid] >= nums[left] && nums[mid] >= nums[right]) {
                    left = mid + 1;
                } else if (nums[mid] <= nums[left] && nums[mid] <= nums[right]) {
                    right = mid;
                } else if (nums[mid] >= nums[left] && nums[mid] <= nums[right]) {
                    return nums[left];
                }
                mid = left + (right - left) / 2;
            }
            return nums[mid];
        }
    }

     public static void main(String[] args) {
//        new Q153().new Solution().findMin(new int[] { 3, 4, 5, 1, 2 });
        new Q153().new Solution().findMin(new int[] { 2, 1 });

     }
}
