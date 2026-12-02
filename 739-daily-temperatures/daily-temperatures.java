class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
    int []ans=new int[temperatures.length];
   /* for(int i=0;i<temperatures.length;i++){
     ans[i]=0;
    for(int j=i+1;j<temperatures.length;j++){
    if(temperatures[i]<temperatures[j]){
       ans[i]=j-i;
       break;
    }
    }
    }*/

    Stack< Integer>stack=new Stack<>();
    for(int i=temperatures.length-1;i>=0;i--){
        while(!stack.isEmpty()&&temperatures[stack.peek()]<=temperatures[i]){
            stack.pop();
        }
        if(!stack.isEmpty()){
            ans[i]=stack.peek()-i;
        }
        stack.push(i);
    }
    return ans;
}
}