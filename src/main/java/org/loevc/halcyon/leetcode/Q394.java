package org.loevc.halcyon.leetcode;

import java.util.Stack;

public class Q394 {

    class Solution {
        public String decodeString(String s) {
            char[] chars = s.toCharArray();

            int flag = 0;
            s = "";
            Stack<Integer> stack = new Stack();
            Stack<String> stackStr = new Stack();
            int cnt = 0;
            int i = 0;
            while (i < chars.length) {
                if (chars[i] >= '0' && chars[i] <= '9') {
                    cnt = cnt * 10 + (chars[i] - '0');
                    ++i;
                    continue;
                }
                if (chars[i] == '[') {
                    stackStr.push(s);
                    stack.push(cnt);
                    cnt = 0;
                    s = "";
                    ++i;
                    continue;
                }
                if (chars[i] == ']') {
                    String temp = "";
                    int len = stack.pop();
                    String pre = stackStr.pop();
                    for (int j = 0; j < len; ++j) {
                        temp += s;
                    }

                    s = pre + temp;
                    ++i;
                    continue;
                }
                s += chars[i];
                ++i;
            }
            return s;
        }
    }

     public static void main(String[] args) {
//        new Q394().new Solution().decodeString("3[a]2[bc]");
//        new Q394().new Solution().decodeString("3[a2[c]]");
        new Q394().new Solution().decodeString("3[z]2[2[y]pq4[2[jk]e1[f]]]ef");
     }
}
