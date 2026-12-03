class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                int j=0;
                int count=0;
                int []arr=new int[2];
               while(!stack.isEmpty()&&j!=2){
                arr[j]=stack.pop();
                j++;
               }
               count=arr[0]+arr[1];
               stack.push(arr[1]);
               stack.push(arr[0]);
               stack.push(count);
            }
            else if(operations[i].equals("D")){
                stack.push(2*stack.peek());
            }
            else if(operations[i].equals("C")){
                stack.pop();
            }
            else{
                int num=Integer.parseInt(operations[i]);
                stack.push(num);
            }
        }
        int count=0;
        while(!stack.isEmpty()){
            count+=stack.pop();
        }
        return count;
    }
}