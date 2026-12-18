class Solution {
    int[] dp ;
    public int f(int n) {
        if(n == 0 || n == 1){
            return n;
        }
        if(dp[n]!=0){
            return dp[n];
        }
        dp[n] = f(n-1)+ f(n-2);
        return dp[n];
    }
    public int fib(int n){
        dp = new int[n+1];
        f(n);
        return f(n);
    }
}