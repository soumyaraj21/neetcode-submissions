class Solution {
    public boolean carPooling(int[][] trips, int capacity) {
        Arrays.sort(trips, (a, b) -> Integer.compare(a[1], b[1]));
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b)->Integer.compare(a[0], b[0]));
        int currentPassengers=0;
        for(int i=0;i<trips.length;i++){
            while (!pq.isEmpty() && pq.peek()[0] <= trips[i][1]) {
    currentPassengers -= pq.poll()[1];
}
currentPassengers += trips[i][0];
if (currentPassengers > capacity) {
    return false;
}
pq.offer(new int[]{trips[i][2], trips[i][0]});
        }
        return true;
    }
}