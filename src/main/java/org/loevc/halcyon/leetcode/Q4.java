package org.loevc.halcyon.leetcode;

public class Q4 {

    /**
     * 这个做法复杂度肯定不对啊
     */
    class Solution {
        public double findMedianSortedArrays(int[] nums1, int[] nums2) {
            int[] res = combine(nums1, nums2);
            int length = res.length;
            if ((length & 1) == 1) {
                return res[length / 2];
            } else {
                return (res[length / 2] + res[length / 2 - 1]) * 1.0 / 2;
            }
        }

        private int[] combine(int[] nums1, int[] nums2) {
            int[] res = new int[nums1.length + nums2.length];
            int i = 0;
            int j = 0;
            int idx = 0;
            while (i < nums1.length && j < nums2.length) {
                if (nums1[i] > nums2[j]) {
                    res[idx++] = nums2[j++];
                } else {
                    res[idx++] = nums1[i++];
                }
            }
            if (i == nums1.length) {
                for (; j < nums2.length; ++j) {
                    res[idx++] = nums2[j];
                }
            } else {
                for (; i < nums1.length; ++i) {
                    res[idx++] = nums1[i];
                }
            }
            return res;
        }
    }

     public static void main(String[] args) {
//        new Q4().new Solution().findMedianSortedArrays(new int[] { 1, 3 }, new int[] { 2 });
        new Q4().new Solution().findMedianSortedArrays(new int[] { 1, 2 }, new int[] { 3, 4 });
     }
}
