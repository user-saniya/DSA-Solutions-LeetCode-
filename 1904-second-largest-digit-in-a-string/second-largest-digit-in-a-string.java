class Solution {
    public int secondHighest(String s) {
        int j=0;
        int max=Integer.MIN_VALUE;
        int secMax=Integer.MIN_VALUE;
        ArrayList<Integer>list=new ArrayList<>();
    while(j<s.length()){
        char ch=s.charAt(j);
     if(ch=='0'||ch=='1'||ch=='2'||ch=='3'||ch=='4'||ch=='5'||ch=='6'||ch=='7'||ch=='8'||ch=='9'){
        int n=ch-'0';
        list.add(n);
     }
     j++;
    }
    for(int i=0;i<list.size();i++){
        if(list.get(i)>max){
            secMax=max;
            max=list.get(i);
        }
        else if(list.get(i)>secMax&&list.get(i)!=max){
            secMax=list.get(i);
        }
    }

    return secMax==Integer.MIN_VALUE?-1:secMax;

    }
}