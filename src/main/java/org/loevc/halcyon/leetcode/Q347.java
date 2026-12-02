package org.loevc.halcyon.leetcode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class Q347 {

    class Solution {
        public int[] topKFrequent(int[] nums, int k) {
            // 建一个堆，用频率作为节点的值，大顶堆
            Map<Integer, Integer> map = new HashMap<>();
            for (int i : nums) {
                map.put(i, map.getOrDefault(i, 0) + 1);
            }
            int n = map.size();
            int[] freNums = new int[n];
            int idx = 0;
            for (Map.Entry<Integer, Integer> e : map.entrySet()) {
                freNums[idx++] = e.getValue();
            }

            for (int i = n / 2 - 1; i >= 0; --i) {
                siftDown(freNums, i, freNums.length);
            }

            int size = freNums.length;
            Set<Integer> sets = new HashSet<>();
            for (int i = 0; i < k; ++i) {
                int top = poll(freNums, --size);
                sets.add(top);
            }

            int[] ans = new int[k];
            idx = 0;
            for (Map.Entry<Integer, Integer> e : map.entrySet()) {
                if (sets.contains(e.getValue())) {
                    ans[idx++] = e.getKey();
                }
            }
            return ans;

        }

        private int poll(int[] nums, int size) {
            int top = nums[0];
            swap(nums, 0, size);
            siftDown(nums, 0, size);
            return top;
        }

        private void siftDown(int[] nums, int i, int size) {
            int max = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < size && nums[left] > nums[max]) {
                max = left;
            }
            if (right < size && nums[right] > nums[max]) {
                max = right;
            }
            if (max != i) {
                swap(nums, i, max);
                siftDown(nums, max, size);
            }
        }

        private void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
    }

     public static void main(String[] args) {
        new Q347().new Solution().topKFrequent(new int[] { 1,2,1,2,1,2,3,1,3,2 }, 2);
     }
}
