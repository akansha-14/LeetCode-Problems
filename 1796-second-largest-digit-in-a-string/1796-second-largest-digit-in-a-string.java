class Solution {
    public int secondHighest(String s) {
        int[] num=new int[10];
        char[] arr=s.toCharArray();
        for(int i=0;i<arr.length;i++){
            if(Character.isDigit(arr[i])){
                num[arr[i] - '0'] = 1;}}
            PriorityQueue<Integer> pq=new PriorityQueue<>();
            for(int i=0;i<num.length;i++){
                if(num[i]==1){
                    pq.add(i);
                }}
            if(pq.size()<2){
                return -1;
            }
            while(pq.size()>2){
            pq.poll();}
            return pq.peek();
                
            }}
            
