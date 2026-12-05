package org.loevc.halcyon.leetcode;

public class QDW197Q2 {

    class Solution {
        public String decryptMessage(String s) {
            char[] chars = s.toCharArray();
            int n = chars.length;
            String ans = "";
            char[] cc = new char[n];
            int idx = n - 1;
            for (int i = n - 1; i >= 0; --i) {
                String str = "";
                String toNum = "";
                int offset = 0;
                int suf = 0;
                while (i >= 0) {
                    char c = chars[i];
                    if (chars[i] >= '0' && chars[i] <= '9') {
                        toNum = chars[i] + toNum;
                    } else if (chars[i] == '#') {
                        int num = Integer.parseInt(toNum);
                        offset = num % 26;
                        suf = 26 - offset;
                    } else if (chars[i] == ' ') {
                        break;
                    } else {
                        if ((c - offset) < 'a') {
                            // ans = (char) (c + suf) + ans;
                            cc[idx--] = (char) (c + suf);
                        } else {
                            // ans = (char) (c - offset) + ans;
                            cc[idx--] = (char) (c - offset);
                        }
                    }
                    --i;
                }
                // if (i < n && chars[i] == ' ') continue;
                if (i != -1)
                    // ans = ' ' + ans;
                    cc[idx--] = ' ';
            }
            return new String(cc, idx + 1, n - idx - 1);
        }
    }

     public static void main(String[] args) {
     }
}
