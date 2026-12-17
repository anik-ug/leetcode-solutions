class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        if (n <= 2) return n;

        int[] left = new int[n];
        int[] right = new int[n];

        left[0] = 1;
        left[1] = 2;
        for (int i = 2; i < n; i++) {
            long a = (long) nums[i] - nums[i - 1];
            long b = (long) nums[i - 1] - nums[i - 2];
            left[i] = (a == b) ? left[i - 1] + 1 : 2;
        }

        right[n - 1] = 1;
        right[n - 2] = 2;
        for (int i = n - 3; i >= 0; i--) {
            long a = (long) nums[i + 1] - nums[i];
            long b = (long) nums[i + 2] - nums[i + 1];
            right[i] = (a == b) ? right[i + 1] + 1 : 2;
        }

        int ans = 2;
        for (int i = 0; i < n; i++) {
            if (i > 0) ans = Math.max(ans, left[i - 1] + 1);
            if (i < n - 1) ans = Math.max(ans, right[i + 1] + 1);

            if (i > 0 && i < n - 1) {
                long D = (long) nums[i + 1] - nums[i - 1];
                if (D % 2 != 0) continue;
                long d = D / 2;

                int L = left[i - 1];
                int R = right[i + 1];

                int lu = 1;
                if (L < 2) lu = L;
                else if ((long) nums[i - 1] - nums[i - 2] == d) lu = L;

                int ru = 1;
                if (R < 2) ru = R;
                else if ((long) nums[i + 2] - nums[i + 1] == d) ru = R;

                ans = Math.max(ans, lu + 1 + ru);
            }
        }
        return ans;
    }
}