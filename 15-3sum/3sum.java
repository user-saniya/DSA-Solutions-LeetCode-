class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
         Set<List<Integer>>result=new HashSet<>();
         ArrayList<Integer>list=new ArrayList<>();
         int n=nums.length;
         Arrays.sort(nums);
         for(int i=0;i<n-2;i++){
            int j=i+1;
            int k=n-1;
            while(j<k){
                if(nums[i]+nums[j]+nums[k]==0){
                    result.add(Arrays.asList(nums[i],nums[j],nums[k]));
                    j++;
                    k--;

                }
                else if(nums[i]+nums[j]+nums[k]>0){
                    k--;
                }
              else{
                j++;
              }
            }
         }
        return new ArrayList<>(result);
    }
}