package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q39 {

    class Solution {
        private List<List<Integer>> ans = new ArrayList<>();

        public List<List<Integer>> combinationSum(int[] candidates, int target) {
            dfs(candidates, target, new ArrayList(), 0, 0);
            return ans;
        }

        private void dfs(int[] candidates, int target, List<Integer> path, int curSum, int start) {
            if (curSum == target) {
                ans.add(new ArrayList(path));
                return;
            }
            for (int i = start; i < candidates.length; ++i) {
                if (curSum + candidates[i] > target) {
                    continue;

                }
                curSum += candidates[i];
                path.add(candidates[i]);
                dfs(candidates, target, path, curSum, i);
                curSum -= candidates[i];
                path.remove(path.size() - 1);
            }
        }
    }

     public static void main(String[] args) {
     }
}
