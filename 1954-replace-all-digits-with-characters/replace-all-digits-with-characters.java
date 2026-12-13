class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb=new StringBuilder(s);
        for(int i=1;i<s.length();i+=2){
             int p=s.charAt(i)-'0';
             char ch=shift(s.charAt(i-1),p);
             sb.setCharAt(i,ch);
        }
       return  sb.toString();
        }
        char shift(char c,int x){
            return (char)(c+x);
        }
}