class Solution {
    public String longestCommonPrefix(String[] strs){
        int length=strs.length;
        int count=strs[0].length();
        if(strs.length==1){
            return strs[0];
        }
        String result=strs[0];
          for(int i=1;i<strs.length;i++){
            int j=0;
            while(j<strs[i].length()&&j<count){
                if(strs[i].charAt(j)==result.charAt(j)){
                j++;
                }
                else{
                    break;
                }

            }
            count=j;
          }
        return result.substring(0,count);
    }
}