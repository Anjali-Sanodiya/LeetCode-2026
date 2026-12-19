class Solution {
    public long maximumSubarraySum(int[] nums, int k) {
        int n=nums.length;
        long cs=0, ms= 0;

        Map<Integer,Integer> map = new HashMap<>();

        int i=0, j=i;
        while(j < n){
            cs+= nums[j];
            map.put(nums[j], map.getOrDefault(nums[j],0)+1);
            while(j-i+1 == k){
                if(map.size()==k){
                    ms=Math.max(ms,cs);
                }
                cs -= nums[i];
                map.put(nums[i], map.get(nums[i])-1);
                if(map.get(nums[i])==0){
                    map.remove(nums[i]);
                }
                i++;
            }
            j++;
        }
        return ms;
    }

}