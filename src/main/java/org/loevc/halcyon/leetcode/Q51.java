package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q51 {

    class Solution {

        private final int[][] DIRECTIONS = { { -1, -1 }, { -1, 0 }, { -1, 1 }, { 0, -1 }, { 0, 1 }, { 1, -1 }, { 1, 0 },
                { 1, 1 } };

        private List<List<String>> ans = new ArrayList();

        public List<List<String>> solveNQueens(int n) {
            char[][] qArr = new char[n][n];
            int[][] flag = new int[n][n];
            for (int i = 0; i < n; ++i) {
                Arrays.fill(qArr[i], '.');
            }
            for (int j = 0; j < n; ++j) {
                qArr[0][j] = 'Q';
                opFlag(0, j, flag, 1);
                dfs(qArr, 0, j, flag);
                opFlag(0, j, flag, -1);
                qArr[0][j] = '.';
            }
            return ans;
        }

        private void opFlag(int i, int j, int[][] flag, int op) {
            if (i == flag.length)
                return;
            for (int[] direct : DIRECTIONS) {
                if (direct[0] <= 0)
                    continue;
                int x = i + direct[0];
                int y = j + direct[1];
                while (x >= 0 && x < flag.length && y >= 0 && y < flag.length) {
                    flag[x][y] += op;
                    x += direct[0];
                    y += direct[1];
                }
            }
        }

        private void dfs(char[][] qArr, int i, int j, int[][] flag) {
            if (i == flag.length - 1) {
                ansAdd(qArr);
                return;
            }
            for (int y = 0; y < flag.length; ++y) {
                if (flag[i + 1][y] == 0) {
                    qArr[i + 1][y] = 'Q';
                    opFlag(i + 1, y, flag, 1);
                    dfs(qArr, i + 1, y, flag);
                    opFlag(i + 1, y, flag, -1);
                    qArr[i + 1][y] = '.';
                }
            }
        }

        private void ansAdd(char[][] chars) {
            List<String> list = new ArrayList();
            for (int i = 0; i < chars.length; ++i) {
                list.add(new String(chars[i]));
            }
            ans.add(list);
        }
    }

     public static void main(String[] args) {
        new Q51().new Solution().solveNQueens(4);
     }
}
