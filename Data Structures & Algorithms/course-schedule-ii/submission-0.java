class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        for(int pre[]:prerequisites){
            int a=pre[0];
            int b=pre[1];
            adj.get(b).add(a);
        }
        int indegree[]=new int[numCourses];
        for(int i=0;i<numCourses;i++){
        for(int neighbour: adj.get(i)){
            indegree[neighbour]++;
        }
    }
    Queue<Integer> q=new LinkedList<>();
    for(int i=0;i<numCourses;i++){
        if(indegree[i]==0){
            q.offer(i);
        }
    }
    int order[]=new int[numCourses];
    int count=0;
    while(!q.isEmpty()){
       int course=q.poll();
       order[count]=course;
       count++;
    for(int neighbour:adj.get(course)){
        indegree[neighbour]--;
        if(indegree[neighbour]==0){
            q.offer(neighbour);
        }
    }
    }
    if(count==numCourses){
        return order;
    }
    return new int[0];
    }
}
