class Solution {
    public void sortColors(int[] nums) {
    // for(int i=0;i<nums.length;i++){
    //     for(int j=0;j<i;j++){
    //         if(nums[j]>nums[i]){
    //             int swap=nums[j];
    //             nums[j]=nums[i];
    //             nums[i]=swap;
    //         }
    //     }
    int mid=0;
    int low=0;
    int high=nums.length-1;
    while(mid<=high){
        if(nums[mid]==0){
            int swap=nums[mid];
            nums[mid]=nums[low];
            nums[low]=swap;
            mid++;
            low++;
        }
        else if(nums[mid]==2){
            int swap=nums[mid];
            nums[mid]=nums[high];
            nums[high]=swap;
            high--;
        }
        else{
            mid++;
        }
        
    }
    }
    }