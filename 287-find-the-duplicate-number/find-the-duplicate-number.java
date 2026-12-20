class Solution {
    public int findDuplicate(int[] nums) {
    HashSet<Integer> has=new HashSet<>();
    for(int i=0;i<nums.length;i++){
        if(has.contains(nums[i])==false){
            has.add(nums[i]);
        }
        else{
            return nums[i];
        }
    }
    return -1;
    }
}