class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
    //   int [] ans=new int[nums1.length];
    //  for(int i=0;i<nums1.length;i++){
    //      ans[i]=-1;
    //     for(int j=0;j<nums2.length-1;j++){
    //         if(nums1[i]==nums2[j]){
    //             int k=j+1;
    //             while(k<nums2.length){
    //              if(nums2[j]<nums2[k]){
    //                 ans[i]=nums2[k];
    //                 break;
    //              }
    //              k++;
    //             }
    //         }
    //     }
    //  }
    HashMap<Integer,Integer>map=new HashMap<>();
   Stack<Integer>stack=new Stack<>();
   for(int i=0;i<nums2.length;i++){
    while(!stack.isEmpty()&&stack.peek()<=nums2[i]){
       map.put(stack.pop(),nums2[i]);
    }
    stack.push(nums2[i]);
   }
   while(!stack.isEmpty()){
    map.put(stack.pop(),-1);
   }
   for(int i=0;i<nums1.length;i++){
    nums1[i]=map.get(nums1[i]);
    }
    return nums1;
}
}