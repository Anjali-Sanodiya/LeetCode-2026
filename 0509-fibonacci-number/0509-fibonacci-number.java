class Solution {
    public int fib(int n) {

        if(n==0 || n==1)   return n;        // Tabulation/ bottom-up approach
        int dp[] = new int[n+1];

        dp[0]=0;
        dp[1]=1;

        for(int i=2;i<n+1;i++){
            dp[i]= dp[i-1]+dp[i-2];
        }
        return dp[n];
    }
}




// public int fib(int n) {
//         int dp[]= new int[n+1];          // Memoization/ Top-down approach
//         Arrays.fill(dp,-1);
//         return helper(n, dp);
//     }

    // int helper(int n, int[] dp){
    //     if(n==0 || n==1)   return n;
    //     if(dp[n] != -1)   return dp[n];

    //     int f1= helper(n-1, dp);
    //     int f2= helper(n-2, dp);

    //     dp[n]= f1+f2;
    //     return dp[n];
    // }
