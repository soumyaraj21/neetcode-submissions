class Solution {
    public int countComponents(int n, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int edge[]:edges){
            int a=edge[0];
            int b=edge[1];
            adj.get(a).add(b);
            adj.get(b).add(a);
        }
        int count=0;
        boolean visited[]=new boolean[n];
        for(int i=0;i<n;i++){
            if(!visited[i]){
                count++;
                bfs(i, adj, visited);
            }
        }
return count;
    }
        public void bfs(int start, List<List<Integer>> adj, boolean[] visited){
    Queue<Integer> q = new LinkedList<>();
    q.add(start);
    visited[start] = true;
    while(!q.isEmpty()){
        int node = q.poll();
        for(int neighbor : adj.get(node)){
            if(!visited[neighbor]){
                visited[neighbor] = true;
                q.add(neighbor);
            }
        }
    }
        }
}

