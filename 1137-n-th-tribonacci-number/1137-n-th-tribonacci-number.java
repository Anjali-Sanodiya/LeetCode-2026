// class Solution {
//     public int tribonacci(int n) {
//         int dp[]= new int[n+1];
//         Arrays.fill(dp,-1);
//         return helper(n, dp);
//     }

//     public int helper(int n,int dp[]){
//         if(n==0)  return 0;
//         if(n==1 || n==2)  return 1;
//         if(dp[n] != -1)  return dp[n];

//         int f1= helper(n-1,dp);
//         int f2= helper(n-2,dp);
//         int f3= helper(n-3,dp);

//         return f1+f2+f3;
//     }

// }




class Solution {
    public int tribonacci(int n) {
        return helper(n);
    }

    public int helper(int n){
        int dp[] = new int[n+1];
        if(n==0)  return 0;
        if(n==1 || n==2)  return 1;
        
        dp[0]=0;
        dp[1]=1;
        dp[2]=1;
        for(int i=3;i<n+1;i++){
            dp[i]= dp[i-1]+dp[i-2]+dp[i-3];
        }
        return dp[n];

    }
}