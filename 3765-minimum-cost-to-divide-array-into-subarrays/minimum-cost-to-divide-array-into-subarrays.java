class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;
        long[] P = new long[n + 1];
        long[] C = new long[n + 1];
        for (int i = 0; i < n; i++) {
            P[i + 1] = P[i] + nums[i];
            C[i + 1] = C[i] + cost[i];
        }

        long[] dp = new long[n + 1];
        Arrays.fill(dp, Long.MAX_VALUE);
        dp[0] = 0;

        for (int r = 1; r <= n; r++) {
            for (int j = 0; j < r; j++) {
                long val = dp[j] + P[r] * (C[r] - C[j]) + (long) k * (C[n] - C[j]);
                if (val < dp[r]) dp[r] = val;
            }
        }
        return dp[n];
    }
}