class Solution {
    public boolean validTree(int n, int[][] edges) {
 if(edges.length!=n-1){
    return false;
 }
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
 boolean visited[]=new boolean[n];
 dfs(0,adj,visited);
 for(int i=0;i<n;i++){
    if(!visited[i]){
        return false;
    }
 }
 return true;
    }
 public void dfs(int i,List<List<Integer>> adj,boolean[] visited){
    visited[i]=true;
    for(int neighbour:adj.get(i)){
        if(!visited[neighbour]){
            dfs(neighbour,adj,visited);
        }
    }
 }
}

