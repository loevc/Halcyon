package org.loevc.halcyon.leetcode;

public class Q31 {

    /**
     * 理解起来有点难，但是可以自己画图试试，发现字典序的规律
     */
    class Solution {
        public void nextPermutation(int[] nums) {
            int n = nums.length;
            int i = n - 1;
            while (i >= 1 && nums[i - 1] >= nums[i]) {
                i--;
            }
            if (i - 1 >= 0) {
                int j = n - 1;
                while (nums[j] <= nums[i - 1]) {
                    j--;
                }
                swap(nums, i - 1, j);
            }
            reverse(nums, i, n - 1);
        }

        private void reverse(int[] nums, int left, int right) {
            while (left < right) {
                swap(nums, left++, right--);
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

     public static void main(String[] args) {
     }
}
