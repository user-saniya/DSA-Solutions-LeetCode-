class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer>stack=new Stack<>();
        for(int i=0;i<operations.length;i++){
            if(operations[i].equals("+")){
                int a=stack.pop();
                int b=stack.pop();
               stack.push(b);
               stack.push(a);
               stack.push(a+b);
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