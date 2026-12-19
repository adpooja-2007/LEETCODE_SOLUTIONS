class Solution {
    int[] points;
    int[] dp;

    public int help(int i) {
        if (i < 0)
            return 0;

        if (dp[i] != -1)
            return dp[i];

        return dp[i] = Math.max(
            help(i - 1),
            points[i] + help(i - 2)
        );
    }

    public int deleteAndEarn(int[] nums) {
        int max = 0;

        for (int num : nums)
            max = Math.max(max, num);

        points = new int[max + 1];

        for (int num : nums)
            points[num] += num;

        dp = new int[max + 1];
        Arrays.fill(dp, -1);

        return help(max);
    }
}