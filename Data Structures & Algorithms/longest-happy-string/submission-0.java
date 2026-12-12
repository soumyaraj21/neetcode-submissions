
class Solution {
    public String longestDiverseString(int a, int b, int c) {
        PriorityQueue<int[]> pq = new PriorityQueue<>(
            (x, y) -> Integer.compare(y[1], x[1])
        );
        if (a > 0) pq.add(new int[]{0, a});
        if (b > 0) pq.add(new int[]{1, b});
        if (c > 0) pq.add(new int[]{2, c});
        StringBuilder sb = new StringBuilder();
        while (!pq.isEmpty()) {
            int[] first = pq.poll();
            int n = sb.length();
            if (n >= 2 &&
                sb.charAt(n - 1) == (char)('a' + first[0]) &&
                sb.charAt(n - 2) == (char)('a' + first[0])) {
                if (pq.isEmpty()) break;
                int[] second = pq.poll();
                sb.append((char)('a' + second[0]));
                second[1]--;
                if (second[1] > 0) {
                    pq.add(second);
                }
                pq.add(first);
            } else {
                sb.append((char)('a' + first[0]));
                first[1]--;
                if (first[1] > 0) {
                    pq.add(first);
                }
            }
        }
        return sb.toString();
    }
}
