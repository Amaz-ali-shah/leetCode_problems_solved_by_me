class Solution {
    public List<List<Integer>> subsets(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        backtrack(result, new ArrayList<>(), nums, 0);
        return result;
    }

    private void backtrack(List<List<Integer>> result,
                           List<Integer> current,
                           int[] nums, int start) {
        result.add(new ArrayList<>(current));   // snapshot of current subset
        for (int i = start; i < nums.length; i++) {
            current.add(nums[i]);               // choose
            backtrack(result, current, nums, i + 1);
            current.remove(current.size() - 1); // un-choose
        }
    }
}
