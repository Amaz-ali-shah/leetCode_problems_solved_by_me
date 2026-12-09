class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int total = 0;
        for (int n : nums) total += n;

        // Impossible: |target| bigger than total, or P isn't an integer
        if (Math.abs(target) > total || ((target + total) & 1) != 0) return 0;

        int s = (target + total) / 2;
        int[] dp = new int[s + 1];
        dp[0] = 1;

        for (int n : nums) {
            for (int j = s; j >= n; j--) {   // iterate backwards!
                dp[j] += dp[j - n];
            }
        }
        return dp[s];
    }
}
