class Solution {
    Integer dp[][];

    public int findTargetSumWays(int[] nums, int target) {
        int n = nums.length;
        dp = new Integer[n + 1][4001];

        return func(nums, target, n);
    }

    int func(int nums[], int target, int n) {
        if (n == 0)
            return dp[n][target + 2000] = target == 0 ? 1 : 0;

        if (dp[n][target + 2000] != null)
            return dp[n][target + 2000];

        int a1 = 0, a2 = 0;

        a1 = func(nums, target - nums[n - 1], n - 1);
        a2 = func(nums, target + nums[n - 1], n - 1);

        return dp[n][target + 2000] = a1 + a2;
    }
}
