class Solution {
    public int minSubArrayLen(int target, int[] nums) {
        int min=Integer.MAX_VALUE;
        int i=0;
        int sum=0;
        for(int j=0;j<nums.length&&i<nums.length;j++){
            sum+=nums[j];
            if(sum==target){
               min= Math.min(j-i+1,min);
            }
            while(sum>target){
                min=Math.min(j-i+1,min);
                sum-=nums[i];
                i++;
                if(sum==target){
                  min=Math.min(j-i+1,min);
            }
        }
        }
        return min==Integer.MAX_VALUE?0:min;
    }
}