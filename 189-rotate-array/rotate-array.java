class Solution{
public void rotate(int[] nums, int k) {
    if(k==0||nums.length==1){
        return ;
    }
    int n=nums.length;
    k=k%n;
 rotate(nums,0,n-1);
 rotate(nums,0,k-1);
 rotate(nums,k,n-1);

}
private void rotate(int []nums,int i,int n){
    while(i<n){
        int temp=nums[i];
        nums[i]=nums[n];
        nums[n]=temp;
        i++;
        n--;
    }
}
}