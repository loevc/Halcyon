package org.loevc.halcyon.leetcode;

import java.util.ArrayList;
import java.util.List;

public class Q155 {

    class MinStack {

        int minIdx = 0;
        List<Integer> list;
        int len;
        Node dummy;

        class Node {
            Integer val;
            Integer idx;
            Node next;

            Node() {
            }

            Node(Integer val) {
                this.val = val;
            }
        }

        public MinStack() {
            list = new ArrayList<>();
            len = list.size();
            dummy = new Node();
        }

        public void push(int value) {
            if (list.isEmpty()) {
                list.add(value);
                ++len;
                minIdx = 0;
                Node node = new Node(value);
                node.idx = 0;
                dummy.next = node;
            } else {
                list.add(value);
                ++len;
                int min = getMin();
                if (value < min) {
                    minIdx = len - 1;
                }
                Node node = new Node(value);
                node.idx = len - 1;
                insertNode(node);
            }
        }

        private void insertNode(Node node) {
            Node cur = dummy.next;
            Node pre = dummy;
            while (true) {
                if (cur == null) {
                    pre.next = node;
                    return;
                }
                if (node.val < cur.val) {
                    pre.next = node;
                    node.next = cur;
                    return;
                }
                pre = pre.next;
                cur = cur.next;
            }
        }

        private void deleteNode(int idx) {
            Node cur = dummy.next;
            Node pre = dummy;
            while (true) {
                if (idx == cur.idx) {
                    pre.next = cur.next;
                    break;
                }
                pre = pre.next;
                cur = cur.next;
            }

            minIdx = dummy.next == null ? -1 : dummy.next.idx;
        }

        public void pop() {

            deleteNode(len - 1);

            list.remove(len - 1);
            len--;
        }

        public int top() {
            return list.get(len - 1);
        }

        public int getMin() {
            return list.get(minIdx);
        }
    }

    /**
     * Your MinStack object will be instantiated and called as such:
     * MinStack obj = new MinStack();
     * obj.push(value);
     * obj.pop();
     * int param_3 = obj.top();
     * int param_4 = obj.getMin();
     */

     public static void main(String[] args) {
     }
}
