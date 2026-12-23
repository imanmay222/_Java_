class Solution {
    public int fibbo(int n,int dp[]){
        //base case.
        if(n==0 || n==1){
            return dp[n];
        }
        
        if(dp[n]!=-1){
            return dp[n];
        }

        dp[n]=fibbo(n-1,dp)+fibbo(n-2,dp);
        return dp[n];

    }
    public int fib(int n) {
        //using tabular approach from bottom to up. 
        if(n==1 || n==0){
            return n;
        }
        int a=0;
        int b=1;
        int c=0;
        for(int i=2;i<=n;i++){
            c=a+b;
            a=b;
            b=c;
        }return c;



        //using the concept of recursion.
        int dp[]=new int[n+1];
        Arrays.fill(dp,-1);
        dp[0]=0;
        dp[1]=1;
        return fibbo(n,dp);
    }
}