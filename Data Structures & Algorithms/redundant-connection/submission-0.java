
class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int parent[] = new int[edges.length + 1];
        for(int i = 1; i <= edges.length; i++) {
            parent[i] = i;
        }
        for(int edge[] : edges) {
            int u = edge[0];
            int v = edge[1];
            int p1 = find(u, parent);
            int p2 = find(v, parent);
            if(p1 == p2) {
                return edge;
            }
            parent[p1] = p2;
        }
        return new int[0];
    }
    public int find(int x, int parent[]) {
        if(parent[x] == x) {
            return x;
        }
        return parent[x] = find(parent[x], parent);
    }
}
