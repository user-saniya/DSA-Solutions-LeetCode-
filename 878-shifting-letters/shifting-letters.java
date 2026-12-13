class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        StringBuilder sb=new StringBuilder();

        int sum=0;
        for(int i=s.length()-1;i>=0;i--){
         sum = (sum + shifts[i] % 26) % 26;
            char ch=shift(s.charAt(i),sum);
            sb.append(ch);
        }
        sb.reverse();
        return sb.toString();
    }
   char shift(char c, int x) {
    x = x % 26;
    return (char)('a' + (c - 'a' + x) % 26);
    }
}