class Solution {
    public void sortColors(int[] nums) {
    for(int i=0;i<nums.length;i++){
        for(int j=0;j<i;j++){
            if(nums[j]>nums[i]){
                int swap=nums[j];
                nums[j]=nums[i];
                nums[i]=swap;
            }
        }
    }
    }
}