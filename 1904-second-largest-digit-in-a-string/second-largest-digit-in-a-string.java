class Solution {
    public int secondHighest(String s) {
      int max=-1;
      int secMax=-1;
      int i=0;
      while(i<s.length()){
        char ch=s.charAt(i);
        if(ch>='0'&&ch<='9'){
            int n=ch-'0';
            if(n>max){
                secMax=max;
                max=n;
            }
            else if(n>secMax&&n!=max){
                secMax=n;
            }
        }
        i++;
      }
     return secMax;
    }
}