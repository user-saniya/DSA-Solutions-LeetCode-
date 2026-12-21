class Solution {
    public int maximumProduct(int[] nums) {
      //brute force 
       Arrays.sort(nums);
       int n=nums.length-1;
       int max1=nums[n];
       int max2=nums[n-1];
      int max3=nums[n-2];
       int min1=nums[0];
       int min2=nums[1];
      int p1=max1*max2*max3;
       int p2=max1*min1*min2;
       return Math.max(p1,p2);
      }
}