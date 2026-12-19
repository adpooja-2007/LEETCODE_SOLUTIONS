class Solution {
    int[] nums;
    int[] dp;
    public int help(int i){
        if(i==0)
            return nums[0];
        if(i==1)
            return Math.max(nums[0], nums[1]);
        if(dp[i]!=-1){
            return dp[i];
        }
        dp[i]=Math.max(nums[i]+help(i-2),help(i-1));
        return dp[i];
    }
    
    public int rob(int[] nums) {
        int n = nums.length;
        dp = new int[n+1];
        Arrays.fill(dp,-1);
        this.nums = nums;
        return help(n-1);

    }
}