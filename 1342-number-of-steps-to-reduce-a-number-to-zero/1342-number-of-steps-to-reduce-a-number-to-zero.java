class Solution {
    public int numberOfSteps(int num) {
        return helper(num, 0); 
    }

    public int helper(int num, int sc){
        if(num == 0)  return sc;
        if(num %2 == 0){
            return helper(num/2, sc+1);
        } else{
            return helper(num-1, sc+1);
        }
    }
}