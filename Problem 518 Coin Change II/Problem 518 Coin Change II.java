class Solution {
    public int change(int amount, int[] coins) {
        // dp[i] = number of ways to make amount i
        int[] dp = new int[amount + 1];
        dp[0] = 1; // one way to make 0: use nothing

        // Outer loop over coins ensures combinations (not permutations)
        for (int coin : coins) {
            for (int i = coin; i <= amount; i++) {
                dp[i] += dp[i - coin];
            }
        }

        return dp[amount];
    }
                  }
