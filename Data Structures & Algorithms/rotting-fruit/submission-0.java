class Solution {
    public int orangesRotting(int[][] grid) {
        Queue<int[]> q=new LinkedList<>();
        int fresh=0;
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[0].length;j++){
                if(grid[i][j]==2){
                    q.offer(new int[]{i,j});
                }
                if(grid[i][j]==1){
                    fresh++;
                }
            }
        }
                if(fresh==0){
                    return 0;
                }
                int row[]={-1,1,0,0};
                int col[]={0,0,-1,1};
                int minutes=0;
                while(!q.isEmpty() && fresh>0){
                int size=q.size();
                for(int i=0;i<size;i++){
                    int curr[]=q.poll();
                    int r=curr[0];
                    int c=curr[1];
                    for(int k=0;k<4;k++){
                        int newrow=r+row[k];
                        int newcol=c+col[k];
                        if(newrow >= 0 && newrow < grid.length &&
   newcol >= 0 && newcol < grid[0].length &&
   grid[newrow][newcol] == 1) {
    grid[newrow][newcol] = 2;
    fresh--;
    q.offer(new int[]{newrow,newcol});
}
                    }
                }
                minutes++;
            }
            return fresh == 0 ? minutes : -1;
            }
    }

