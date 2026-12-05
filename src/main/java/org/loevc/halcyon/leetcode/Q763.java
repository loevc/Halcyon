package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Q763 {

    class Solution {
        public List<Integer> partitionLabels(String s) {
            int[] starts = new int[26];
            int[] ends = new int[26];
            Arrays.fill(starts, -1);
            Arrays.fill(ends, -1);
            char[] chars = s.toCharArray();
            for (int i = 0; i < chars.length; ++i) {
                char c = chars[i];
                if (starts[c - 'a'] == -1) {
                    starts[c - 'a'] = i;
                } else {
                    ends[c - 'a'] = i;
                }
            }
            int max = 0;
            int last = 0;
            int start = 0;
            int end = 0;
            List<Integer> list = new ArrayList<>();
            for (int i = 0; i < chars.length; ++i) {
                char c = chars[i];
                start = starts[c - 'a'];
                end = ends[c - 'a'];
                max = Math.max(end, max);
                if (i == max) {
                    list.add(i - last + 1);
                    last = i + 1;
                    max++;
                }
            }
            return list;
        }
    }

     public static void main(String[] args) {
     }
}
