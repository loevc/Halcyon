package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q118 {

    class Solution {
        public List<List<Integer>> generate(int numRows) {

            List<Integer> list = new ArrayList();
            List<List<Integer>> ans = new ArrayList();
            list.add(1);
            ans.add(list);
            if (numRows == 1)
                return ans;
            List<Integer> preList = list;
            for (int i = 1; i < numRows; ++i) {
                list = new ArrayList<>();
                list.add(1);
                for (int j = 0; j < preList.size() - 1; ++j) {
                    list.add(preList.get(j) + preList.get(j + 1));
                }
                list.add(1);
                ans.add(list);
                preList = list;
            }
            return ans;
        }
    }

     public static void main(String[] args) {
     }
}
