package org.loevc.halcyon.leetcode;

public class Q34 {

    class Solution {
        public int[] searchRange(int[] nums, int target) {
            if (nums.length == 0)
                return new int[] { -1, -1 };
            int l = 0;
            int r = nums.length - 1;
            int mid = l + (r - l) / 2;
            while (l < r) {
                if (nums[mid] == target) {
                    break;
                } else if (nums[mid] < target) {
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
                mid = l + (r - l) / 2;
            }
            if (nums[mid] != target)
                return new int[] { -1, -1 };
            int ll = 0;
            int lr = mid;
            int lmid = ll + (lr - ll) / 2;

            while (ll < lr) {
                if (nums[lmid] < target) {
                    ll = lmid + 1;
                } else {
                    lr = lmid;
                }
                lmid = ll + (lr - ll) / 2;
            }

            // 这下面部分rl rmid 写成了 ll lmid 还能通过一些测试用例
            // 核心点还是左右边界问题
            int rr = nums.length - 1;
            int rl = mid;
            int rmid = rl + (rr - rl + 1) / 2;

            while (rl < rr) {
                if (nums[rmid] > target) {
                    rr = rmid - 1;
                } else {
                    rl = rmid;
                }
                rmid = rl + (rr - rl + 1) / 2;
            }

            return new int[] { lmid, rmid };

        }
    }

     public static void main(String[] args) {
        new Q34().new Solution().searchRange(new int[] { 5, 7, 7, 8, 8, 10 }, 8);
     }
}
