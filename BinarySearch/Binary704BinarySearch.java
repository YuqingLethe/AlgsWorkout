package BinarySearch;

public class Binary704BinarySearch {
    class Solution {
        public int search1(int[] nums, int target) {

            int start = 0;
            int end = nums.length - 1;

            while (start + 1 < end) {
                int mid = start + (end - start) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] > target) {
                    end = mid - 1;
                } else {
                    start = mid++;
                }
            }
            if (nums[start] == target) {
                return start;
            }
            if (nums[end] == target) {
                return end;
            }
            return -1;

        }

        public int search(int[] nums, int target) {
            int start = 0;
            int end = nums.length - 1;

            while (start + 1 < end) {
                int mid = start + (end - start) / 2;
                if (nums[mid] == target) {
                    return mid;
                } else if (nums[mid] > target) {
                    end = mid;
                } else {
                    start = mid++;
                }
            }
            if (nums[0] == target) {
                return 0;
            }
            if (nums[nums.length - 1] == target) {
                return nums.length - 1;
            }
            return -1;
        }

        /**
         * 我这种mid是取左的运算，以【1，2】taraget=2 为例子，永远不会到2.因此结尾查一下最后一个元素即可
         */
        public int search_LeanLeftCheckLastElement(int[] nums, int target) {
            int lo = 0;
            int hi = nums.length - 1;
            while (lo < hi) {
                int mid = lo + (hi - lo)/2;
                // System.out.println("low=" + lo + "mid=" + mid);
                if (nums[mid] == target) {
                    return mid;
                }
                if (nums[mid] < target) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            if (lo == hi && nums[lo] == target) {
                return lo;
            }
            return -1;
        }
    }

    /**
     * 最簡潔答案, #259 的helper function
     */
    private int binarySearch(int[] nums, int target,  int startIndex ) {
        int left = startIndex;
        int right = nums.length - 1;
        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (nums[mid] < target) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        return left;
    }
}
