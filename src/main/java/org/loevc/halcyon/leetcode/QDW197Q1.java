package org.loevc.halcyon.leetcode;

public class QDW197Q1 {

    class Solution {
        public int candyDistribution(int numAdults, int numChildren) {
            int ans = 0;
            while (true) {
                numAdults -= 4;
                numChildren -= 8;
                if (numAdults < 0) {
                    numChildren += numAdults;
                }
                if (numChildren < 0) {
                    numAdults += numChildren;
                }
                if (numChildren < 0)
                    return ans;
                if (numChildren < 0 && numAdults < 0)
                    break;
                if (numAdults < 0) {
                    numAdults = 0;
                }
                if (numChildren < 0) {
                    numChildren = 0;
                }
                ans += 5;
            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
