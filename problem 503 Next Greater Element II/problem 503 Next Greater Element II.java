import java.util.*;

class Solution {
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int[] res = new int[n];
        Deque<Integer> stack = new ArrayDeque<>(); // stores indices

        for (int i = 2 * n - 1; i >= 0; i--) {
            int idx = i % n;

            // Pop everything <= current (they can't be a "next greater" for anyone earlier)
            while (!stack.isEmpty() && nums[stack.peek()] <= nums[idx]) {
                stack.pop();
            }

            // Only write the result on the first real pass
            if (i < n) {
                res[idx] = stack.isEmpty() ? -1 : nums[stack.peek()];
            }

            stack.push(idx);
        }
        return res;
    }
}
