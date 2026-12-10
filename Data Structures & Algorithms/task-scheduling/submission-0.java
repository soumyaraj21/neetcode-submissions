class Solution {
    public int leastInterval(char[] tasks, int n) {
        int freq[]=new int[26];
        for(char ch:tasks){
            freq[ch-'A']++;
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>(Collections.reverseOrder());
 for(int f:freq){
    if(f>0){
        pq.offer(f);
    }
 }
    Queue<int[]> cooldown=new LinkedList<>();
    int time=0;
    while(!pq.isEmpty() || !cooldown.isEmpty()){
        time++;
        if(!cooldown.isEmpty() && cooldown.peek()[1] == time){
    int[] ready = cooldown.poll();
    pq.offer(ready[0]);
}
        if(!pq.isEmpty()){
            int count=pq.poll();
            count--;

            if(count > 0){
    cooldown.offer(new int[]{count, time + n + 1});
        }

        }

    }
return time;
 }
    }
