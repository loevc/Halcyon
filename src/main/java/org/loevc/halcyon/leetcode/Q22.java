package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q22 {

    class Solution {
        private List<String> ans = new ArrayList<>();

        public List<String> generateParenthesis(int n) {
            int[] path = new int[2 * n];
            dfs(path, 2 * n, 2 * n, 0, 0);
            return ans;

        }

        private void dfs(int[] path, int n, int zeroCnt, int preZero, int idx) {
            if (zeroCnt == n / 2) {
                List<String> list = new ArrayList();
                StringBuilder sb = new StringBuilder();
                for (int p : path) {
                    if (p == 0) {
                        sb.append("(");
                    } else {
                        sb.append(")");
                    }
                }
                ans.add(sb.toString());
                return;
            }
            for (int i = idx; i < n; ++i) {
                if (preZero <= n - zeroCnt) {
                    preZero++;
                    continue;
                }
                path[i] = 1;
                // 如果使用 zeroCnt--, 则会失败。
                // 是因为函数传递的zeroCnt--,是先传递zeroCnt的值，然后再自减，导致传递的值没有变化。 需要使用 --zeroCnt, 先自减，再传递
                dfs(path, n, --zeroCnt, preZero, i + 1);
                path[i] = 0;
                zeroCnt++;
                preZero++;
            }

        }
    }

     public static void main(String[] args) {
        new Q22().new Solution().generateParenthesis(3);
     }
}
