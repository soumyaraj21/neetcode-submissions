class Solution {
    public int[] getOrder(int[][] tasks) {
        int n=tasks.length;
        int sorted[][]=new int[n][3];
        for(int i=0;i<n;i++){
            sorted[i][0]=tasks[i][0];
            sorted[i][1]=tasks[i][1];
            sorted[i][2]=i;
        }
            Arrays.sort(sorted, (a,b) -> Integer.compare(a[0], b[0]));
            PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> {
    if (a[1] != b[1]) {
        return Integer.compare(a[1], b[1]);
    }
    return Integer.compare(a[2], b[2]);
});

            int result[]=new int[n];
            int index=0;
            long time=0;
            int order=0;
               while (order < n) {
            if (pq.isEmpty()) {
                time = Math.max(time, sorted[index][0]);
            }
            while (index < n && sorted[index][0]<= time) {
            pq.offer(sorted[index]);
           index++;
            }
           int current[]=pq.poll();
           result[order++]=current[2];
           time+=current[1];
           }
        return result;

    }
}