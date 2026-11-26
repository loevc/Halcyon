package org.loevc.halcyon.leetcode;

import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Q20 {

    class Solution {

        private Map<Character, Character> map = new HashMap<>();
        {
            map.put('(', ')');
            map.put('[', ']');
            map.put('{', '}');
        }

        public boolean isValid(String s) {
            Stack<Character> stack = new Stack();
            char[] chars = s.toCharArray();
            for (char c : chars) {
                if (map.containsKey(c)) {
                    stack.push(c);
                } else {
                    if (!stack.isEmpty() && c == map.get(stack.pop())) {
                        continue;
                    } else {
                        return false;
                    }

                }
            }
            if (stack.size() > 0)
                return false;
            return true;
        }
    }

     public static void main(String[] args) {
     }
}
