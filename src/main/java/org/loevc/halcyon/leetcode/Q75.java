package org.loevc.halcyon.leetcode;

public class Q75 {

    class Solution {
        public void sortColors(int[] nums) {
            int left = 0;
            int right = nums.length - 1;
            while (right >= left) {
                while (right >= left && nums[left] > 1) {
                    swap(nums, left, right);
                    right--;
                }
                left++;
            }
            left = 0;
            right = nums.length - 1;
            while (right >= left) {
                while (right >= left && nums[right] < 1) {
                    swap(nums, left, right);
                    left++;
                }
                right--;
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

     public static void main(String[] args) {
        new Q75().new Solution().sortColors(new int[]{2, 0, 2, 1, 1, 0});
     }
}
