class Solution {
    public int sumOfTheDigitsOfHarshadNumber(int n) {
        int sum=0;
        int b=n;
        while(b>0){
            int rem=b%10;
            sum+=rem;
            b=b/10;
        }
        if(n%sum==0){
            return sum;
        }
        return -1;
    }
}