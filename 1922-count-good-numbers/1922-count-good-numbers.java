class Solution {
    long mod=1000000007;
    long helper(int x, long n){
        if(n==0)  return 1;
        long half= helper(x,n/2);
        if(n%2==0) return (half*half)%mod;
        return (x*half*half)%mod;
    }
    public int countGoodNumbers(long n) {
        long ep=(n+1)/2;
        long op=n/2;
        long ec=helper(5,ep);
        long oc=helper(4,op);
        return (int)((ec*oc)%mod);
    }
}