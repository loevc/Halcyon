package org.loevc.halcyon.leetcode;

public class Q215 {

    class Solution {
        private int size;

        public int findKthLargest(int[] nums, int k) {
            size = nums.length;
            int n = nums.length;
            for (int i = n / 2 - 1; i >= 0; --i) {
                siftDown(nums, i);
            }
            for (int i = 1; i < k; ++i) {
                poll(nums);
            }
            return nums[0];
        }

        private void poll(int[] nums) {
            swap(nums, 0, --size);
            siftDown(nums, 0);
        }

        private void siftDown(int[] nums, int i) {
            // 大顶堆，递归方式是从后面的非叶子节点，向下递归
            int max = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < size && nums[left] > nums[max]) {
                max = left;
            }
            if (right < size && nums[right] > nums[max]) {
                max = right;
            }
            if (i != max) {
                swap(nums, i, max);
                siftDown(nums, max);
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
