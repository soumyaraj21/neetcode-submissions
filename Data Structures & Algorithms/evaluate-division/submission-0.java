class Solution {
    public double[] calcEquation(
        List<List<String>> equations,double[] values,List<List<String>> queries) {
        Map<String, Map<String, Double>> graph = new HashMap<>();
        for(int i = 0; i < equations.size(); i++) {
            String a = equations.get(i).get(0);
            String b = equations.get(i).get(1);
            double value = values[i];
            graph.putIfAbsent(a, new HashMap<>());
            graph.putIfAbsent(b, new HashMap<>());
            graph.get(a).put(b, value);
            graph.get(b).put(a, 1.0 / value);
        }
        double[] ans = new double[queries.size()];
        for(int i = 0; i < queries.size(); i++) {
            String start = queries.get(i).get(0);
            String end = queries.get(i).get(1);
            if(!graph.containsKey(start) || !graph.containsKey(end)) {
                ans[i] = -1.0;
                continue;
            }
            Set<String> visited = new HashSet<>();
            ans[i] = dfs(start, end, 1.0, graph, visited);
        }
        return ans;
    }
    public double dfs(String current,String destination,double product,Map<String, Map<String, Double>> graph,Set<String> visited) {
        if(current.equals(destination)) {
            return product;
        }
        visited.add(current);
        for(String neighbour : graph.get(current).keySet()) {
            if(!visited.contains(neighbour)) {
                double weight = graph.get(current).get(neighbour);
                double result = dfs(neighbour,destination,product * weight,graph,visited);
                if(result != -1.0) {
                    return result;
                }
            }
        }
        return -1.0;
    }
}
