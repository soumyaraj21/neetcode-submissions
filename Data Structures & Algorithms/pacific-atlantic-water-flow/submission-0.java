class Solution {
    public List<List<Integer>> pacificAtlantic(int[][] heights) {
        int m=heights.length;
        int n=heights[0].length;

        boolean[][] pacific=new boolean[m][n];
        boolean[][] atlantic=new boolean[m][n];
        Queue<int[]> p=new LinkedList<>();
        for(int j=0;j<n;j++){
            p.offer(new int[]{0,j});
            pacific[0][j]=true;
        }
        for(int i=0;i<m;i++){
            if(!pacific[i][0]){
                p.offer(new int[]{i,0});
                    pacific[i][0]=true;
            }
        }
        Queue<int[]> at = new LinkedList<>();
for (int j = 0; j < n; j++) {
    at.offer(new int[]{m - 1, j});
    atlantic[m - 1][j] = true;
}
for (int i = 0; i < m; i++) {
    if (!atlantic[i][n - 1]) {
        at.offer(new int[]{i, n - 1});
        atlantic[i][n - 1] = true;
    }
}
bfs(p, pacific, heights);
bfs(at, atlantic, heights);
List<List<Integer>> result = new ArrayList<>();
for (int i = 0; i < m; i++) {
    for (int j = 0; j < n; j++) {
        if (pacific[i][j] && atlantic[i][j]) {
            result.add(Arrays.asList(i, j));
        }
    }
}

return result;
    }
private void bfs(Queue<int[]> q, boolean[][] visited, int[][] heights) {
    int m = heights.length;
    int n = heights[0].length;
int[][] directions = {
    {-1, 0},
    {1, 0},
    {0, -1},
    {0, 1}
};
while (!q.isEmpty()) {
    int[] cell = q.poll();
    int r = cell[0];
    int c = cell[1];
for (int k = 0; k < 4; k++) {
    int nr = r + directions[k][0];
    int nc = c + directions[k][1];

if (nr >= 0 && nr < m &&
    nc >= 0 && nc < n &&
    !visited[nr][nc] &&
    heights[nr][nc] >= heights[r][c]) {

    visited[nr][nc] = true;
    q.offer(new int[]{nr, nc});
    }
}
}
}
}
