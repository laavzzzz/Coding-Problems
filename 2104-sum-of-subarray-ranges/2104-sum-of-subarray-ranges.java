import java.util.*;

class Solution {
    public long subArrayRanges(int[] nums) {
        return sumOfMax(nums) - sumOfMin(nums);
    }

    // sum over all subarrays of their maximum element
    private long sumOfMax(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>(); // indices, decreasing values

        for (int i = 0; i <= n; i++) {
            // use strictly greater on the right side, >= popped on the left
            // to correctly handle duplicates without double-counting
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] <= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long leftCount = mid - left;
                long rightCount = right - mid;
                sum += (long) nums[mid] * leftCount * rightCount;
            }
            stack.push(i);
        }

        return sum;
    }

    // sum over all subarrays of their minimum element
    private long sumOfMin(int[] nums) {
        int n = nums.length;
        long sum = 0;
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!stack.isEmpty() && (i == n || nums[stack.peek()] >= nums[i])) {
                int mid = stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                int right = i;
                long leftCount = mid - left;
                long rightCount = right - mid;
                sum += (long) nums[mid] * leftCount * rightCount;
            }
            stack.push(i);
        }

        return sum;
    }
}