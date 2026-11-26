package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q79 {

    class Solution {

        private final int[][] DIRECTIONS = { { -1, 0 }, { 1, 0 }, { 0, 1 }, { 0, -1 } };

        public boolean exist(char[][] board, String word) {
            char[] chars = word.toCharArray();
            List<int[]> path = new ArrayList<>();
            boolean[][] state = new boolean[board.length][board[0].length];
            for (int i = 0; i < board.length; ++i) {
                for (int j = 0; j < board[0].length; ++j) {
                    if (board[i][j] != chars[0])
                        continue;
                    path.add(new int[] { i, j });
                    state[i][j] = true;
                    if (dfs(board, chars, state, path)) {
                        return true;
                    }
                    state[i][j] = false;
                    path.remove(path.size() - 1);
                }
            }
            return false;

        }

        private boolean dfs(char[][] board, char[] word, boolean[][] state, List<int[]> path) {
            if (path.size() == word.length) {
                return true;
            }
            int[] cur = path.get(path.size() - 1);
            for (int[] direct : DIRECTIONS) {
                int i = cur[0] + direct[0];
                int j = cur[1] + direct[1];
                if (i >= 0 && i < board.length && j >= 0 && j < board[0].length) {
                    if (state[i][j]) {
                        continue;
                    }
                    if (board[i][j] == word[path.size()]) {
                        path.add(new int[] { i, j });
                        state[i][j] = true;
                        boolean res = dfs(board, word, state, path);
                        state[i][j] = false;
                        path.remove(path.size() - 1);
                        // 这里需要注意，如果dfs返回了true，要向上传递
                        // 如果删除这个判断，会导致在找到一个解之后，继续搜索其他路径，最终返回false
                        if (res)
                            return true;
                    }
                }
            }
            return false;

        }
    }

     public static void main(String[] args) {
        new Q79().new Solution().exist(new char[][] { { 'A', 'B', 'C', 'E' }, { 'S', 'F', 'C', 'S' }, { 'A', 'D', 'E', 'E' } },
                "ABCCED");
     }
}
