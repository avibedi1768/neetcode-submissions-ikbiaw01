class Solution {
    Integer dp[];

    public int rob(int[] nums) {
        int n = nums.length;

        if (n == 1)
            return nums[0];
        if (n == 2)
            return Math.max(nums[0], nums[1]);

        dp = new Integer[n + 1];
        int a1 = Math.max(func1(nums, n), func1(nums, n - 1));

        dp = new Integer[n + 1];
        int a2 = Math.max(func2(nums, n - 1), func2(nums, n - 2));

        return Math.max(a1, a2);
    }

    // 1 -> n - 1
    int func1(int nums[], int n) {
        if (n == 0 || n == 1)
            return dp[n] = 0;
        if (n == 2)
            return dp[n] = nums[1];
        if (n == 3)
            return dp[n] = Math.max(nums[1], nums[2]);

        if (dp[n] != null)
            return dp[n];

        int a1 = 0, a2 = 0;

        // n - 2
        a1 = nums[n - 1] + func1(nums, n - 2);

        // n - 3
        a2 = nums[n - 1] + func1(nums, n - 3);

        return dp[n] = Math.max(a1, a2);
    }

    // 0 -> n - 2
    int func2(int nums[], int n) {
        if (n == 0)
            return dp[n] = 0;
        if (n == 1)
            return dp[n] = nums[0];
        if (n == 2)
            return dp[n] = Math.max(nums[0], nums[1]);

        if (dp[n] != null)
            return dp[n];

        int a1 = 0, a2 = 0;

        // n-2
        a1 = nums[n - 1] + func2(nums, n - 2);

        // n-3
        a2 = nums[n - 1] + func2(nums, n - 3);

        return dp[n] = Math.max(a1, a2);
    }
}
