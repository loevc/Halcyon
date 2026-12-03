package org.loevc.halcyon.leetcode;

public class Q121 {

    class Solution {
        public int maxProfit(int[] prices) {
            int minPrice = prices[0];
            int ans = 0;
            for (int i = 1; i < prices.length; ++i) {
                ans = Math.max(ans, prices[i] - minPrice);
                if (prices[i] < minPrice) {
                    minPrice = prices[i];
                }

            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
