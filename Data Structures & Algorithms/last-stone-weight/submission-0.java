class Solution {
    public int lastStoneWeight(int[] stones) {
       PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
       int difference=0;
       for(int i=0;i<stones.length;i++){
        pq.offer(stones[i]);
       }
        while(pq.size()>=2){
            int first=pq.poll();
            int second=pq.poll();
            difference=first-second;
            if(difference>0){
                pq.add(difference);
            }
       }
       if(pq.isEmpty()){
        return 0;
       }
       return pq.peek();
    }
}
