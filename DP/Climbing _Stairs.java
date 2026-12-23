class Solution {
    public int climbStairs(int n) {

        //base case
        if(n==1 || n==2){
            return n;
        }
        //concept is same as fibonacci series.
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        dp[1]=1;
        dp[2]=2;
        
        for(int i=3;i<n+1;i++){
            dp[i]=dp[i-1]+dp[i-2];
        }

        return dp[n];
    }
}