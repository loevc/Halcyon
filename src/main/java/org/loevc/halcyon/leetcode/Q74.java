package org.loevc.halcyon.leetcode;

public class Q74 {

    class Solution {
        public boolean searchMatrix(int[][] matrix, int target) {
            int m = matrix.length;
            int n = matrix[0].length;
            int u = 0;
            int d = m - 1;
            int l = 0;
            int r = n - 1;

            int midRow;
            int midCol = l + (r - l) / 2;

            // 定位行，不太懂
            // 这里利用了有边界向上取整的知识。
            // 普通二分查找是向下取整，这里是向上取整。这是我的薄弱点，无法正确的处理边界，此处需要加强注意
            while (u < d) {
                midRow = u + (d - u + 1) / 2;
                if (target >= matrix[midRow][0]) {
                    u = midRow;
                } else {
                    d = midRow - 1;
                }

            }
            midRow = u;

            while (l <= r) {
                if (target == matrix[midRow][midCol]) {
                    return true;
                } else if (target > matrix[midRow][midCol]) {
                    l = midCol + 1;
                } else {
                    r = midCol - 1;
                }
                midCol = l + (r - l) / 2;
            }
            return false;
        }

    }

     public static void main(String[] args) {
     }
}
