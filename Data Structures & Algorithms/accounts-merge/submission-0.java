class Solution {
    public List<List<String>> accountsMerge(List<List<String>> accounts) {
        int n=accounts.size();
        int parent[]=new int[n];
        int size[]=new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
            size[i]=1;
        }
        HashMap<String,Integer> map=new HashMap<>();
        for(int i=0;i<n;i++){
            for(int j=1;j<accounts.get(i).size();j++){
                String email=accounts.get(i).get(j);
                if(map.containsKey(email)){
                    union(i,map.get(email),parent,size);
                }
                else{
                    map.put(email,i);
                }
            }
        }
        HashMap<Integer, TreeSet<String>> merged = new HashMap<>();
        for(int i = 0; i < n; i++) {
        int root = find(i, parent);
        merged.putIfAbsent(root, new TreeSet<>());
        for(int j = 1; j < accounts.get(i).size(); j++) {
        merged.get(root).add(accounts.get(i).get(j));
    }
}
List<List<String>> ans = new ArrayList<>();
for(int root : merged.keySet()) {
    List<String> temp = new ArrayList<>();
    temp.add(accounts.get(root).get(0));
    temp.addAll(merged.get(root));
    ans.add(temp);
    }
    return ans;
}
    public int find(int x, int parent[]) {
        if(parent[x] != x) {
            parent[x] = find(parent[x], parent);
        }
        return parent[x];
    }
    public void union(int x, int y, int parent[], int size[]) {
        int p1 = find(x, parent);
        int p2 = find(y, parent);
        if(p1 == p2) {
            return;
        }
        if(size[p1] < size[p2]) {
            parent[p1] = p2;
            size[p2] += size[p1];
        } else {
            parent[p2] = p1;
            size[p1] += size[p2];
        }
    }
}
