class Solution {
    public int countPrimes(int n) {
    int count=0;
    if(n<=1){
        return 0;
    }
     boolean []ans=new boolean [n];
     Arrays.fill(ans,true);
     ans[0]=false;
     ans[1]=false;
     for(int i=2;i<Math.sqrt(n);i++){
        if(isPrime(i)){
        for(int j=2;j*i<n;j++){
          ans[j*i]=false;
        }
        }
     }
     for(boolean  arr:ans){
        if(arr==true){
            count++;
        }
     }
        return count;
    }
   private boolean isPrime(int n){
    for(int i=2;i<Math.sqrt(n);i++){
      if(n%i==0){
        return false;
      }
    }
      return true;
}
}