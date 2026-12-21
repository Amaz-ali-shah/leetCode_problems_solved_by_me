import java.util.*;

class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        // Sentinel 0 at the end forces all remaining bars to be popped.
        int[] h = new int[n + 1];
        System.arraycopy(heights, 0, h, 0, n);
        // h[n] = 0 by default

        Deque<Integer> stack = new ArrayDeque<>(); // stores indices
        int maxArea = 0;

        for (int i = 0; i <= n; i++) {
            // Pop bars taller than (or equal to) current bar h[i]
            while (!stack.isEmpty() && h[stack.peek()] >= h[i]) {
                int height = h[stack.pop()];
                // Left boundary: index on top of stack (or -1 if empty)
                int left = stack.isEmpty() ? -1 : stack.peek();
                int width = i - left - 1;
                maxArea = Math.max(maxArea, height * width);
            }
            stack.push(i);
        }

        return maxArea;
    }
}
