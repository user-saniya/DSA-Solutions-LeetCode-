class Solution {
    public int longestConsecutive(int[] nums) {
        HashMap<Integer,Boolean>map=new HashMap<>();
     int longest=0;
     for(int n:nums){
        map.put(n,false);
     }
     for(int num:nums){
        int currlength=1;
        int nextnum=num+1;
        while(map.containsKey(nextnum)&&map.get(nextnum)==false){
            currlength++;
            map.put(nextnum,true);
            nextnum++;
        }
      int  prevnum=num-1;
        while(map.containsKey(prevnum)&&map.get(prevnum)==false){
            currlength++;
            map.put(prevnum,true);
            prevnum--;
        }
        longest=Math.max(longest,currlength);
     }
     return longest;

    }
}