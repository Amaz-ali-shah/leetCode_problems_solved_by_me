import java.util.*;

class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        // 哈希表：key 是 nums2 中的元素，value 是其下一个更大元素
        Map<Integer, Integer> map = new HashMap<>();
        // 单调栈：存储从右向左遍历时，尚未找到下一个更大元素的候选值
        Deque<Integer> stack = new ArrayDeque<>();

        // 从右向左遍历 nums2
        for (int i = nums2.length - 1; i >= 0; i--) {
            int num = nums2[i];
            // 弹出栈中所有比当前元素小的值，它们不可能是当前元素的答案
            while (!stack.isEmpty() && stack.peek() < num) {
                stack.pop();
            }
            // 此时栈顶元素（如果存在）就是当前元素的下一个更大元素
            map.put(num, stack.isEmpty() ? -1 : stack.peek());
            // 当前元素入栈，供后续元素比较
            stack.push(num);
        }

        // 根据哈希表，为 nums1 中的每个元素构建答案
        int[] result = new int[nums1.length];
        for (int i = 0; i < nums1.length; i++) {
            result[i] = map.get(nums1[i]);
        }
        return result;
    }
}
