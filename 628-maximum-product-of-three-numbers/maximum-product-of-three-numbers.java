class Solution {
    public int maximumProduct(int[] nums) {
    
       Arrays.sort(nums);
       int n=nums.length-1;
       int max1=nums[n],max2=nums[n-1],max3=nums[n-2];
       int min1=nums[0],min2=nums[1];
      int p1=max1*max2*max3,p2=max1*min1*min2;
       return Math.max(p1,p2);
}
    }