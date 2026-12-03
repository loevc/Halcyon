package org.loevc.halcyon.leetcode;

import org.loevc.halcyon.leetcode.util.LeetCodeRunner;

public class Q295 {

    class MedianFinder {

        int[] minHeap;
        int[] maxHeap;

        int minSize;
        int maxSize;

        public MedianFinder() {
            // 是不是搞两个堆。漏斗型的，交界处就是中位数
            minHeap = new int[5 * 10000];
            maxHeap = new int[5 * 10000];
            minSize = 0;
            maxSize = 0;
        }

        public void addNum(int num) {
            if (maxSize > 0 && num < maxHeap[0]) {
                maxHeap[maxSize] = num;
                siftUp(maxHeap, maxSize, 1);
                maxSize++;
            } else if (minSize > 0 && num > minHeap[0]) {
                minHeap[minSize] = num;
                siftUp(minHeap, minSize, -1);
                minSize++;
            } else {
                if (maxSize > minSize) {
                    minHeap[minSize] = num;
                    siftUp(minHeap, minSize, -1);
                    minSize++;
                } else {
                    maxHeap[maxSize] = num;
                    siftUp(maxHeap, maxSize, 1);
                    maxSize++;
                }
            }
            // rebalance
            while (minSize > maxSize) {
                int e = minHeap[0];
                minHeap[0] = minHeap[minSize - 1];
                minSize--;
                siftDown(minHeap, 0, minSize, -1);
                maxHeap[maxSize] = e;
                siftUp(maxHeap, maxSize, 1);
                maxSize++;
            }
            while (maxSize > minSize + 1) {
                int e = maxHeap[0];
                maxHeap[0] = maxHeap[maxSize - 1];
                maxSize--;
                siftDown(maxHeap, 0, maxSize, 1);
                minHeap[minSize] = e;
                siftUp(minHeap, minSize, -1);
                minSize++;
            }

        }

        public double findMedian() {
            if (maxSize != minSize) {
                return maxHeap[0];
            } else {
                return (maxHeap[0] + minHeap[0]) * 1.0 / 2;
            }
        }

        // 上浮
        private void siftUp(int[] arr, int i, int direct) {
            while (i > 0) {
                int parent = (i - 1) / 2;
                if (arr[parent] * direct < arr[i] * direct) {
                    swap(arr, parent, i);
                    i = parent;
                } else {
                    break;
                }
            }
        }

        // 下沉
        private void siftDown(int[] arr, int i, int size, int direct) {
            int max = i;
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            if (left < size && arr[left] * direct > arr[max] * direct) {
                max = left;
            }
            if (right < size && arr[right] * direct > arr[max] * direct) {
                max = right;
            }

            if (max != i) {
                swap(arr, i, max);
                siftDown(arr, max, size, direct);
            }
        }

        private void swap(int[] arr, int i, int j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
        }
    }


    /**
     * Your MedianFinder object will be instantiated and called as such:
     * MedianFinder obj = new MedianFinder();
     * obj.addNum(num);
     * double param_2 = obj.findMedian();
     */

     public static void main(String[] args) throws Exception {
//         LeetCodeRunner.run();
         LeetCodeRunner.run("[\"MedianFinder\",\"addNum\",\"addNum\",\"findMedian\",\"addNum\",\"findMedian\"]","[[],[1],[2],[],[3],[]]");
     }
}
