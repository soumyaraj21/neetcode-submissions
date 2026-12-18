class Solution {
    public void islandsAndTreasure(int[][] grid) {
      Queue<int[]> q=new LinkedList<>();
      for(int i=0;i<grid.length;i++){
        for(int j=0;j<grid[0].length;j++){
            if(grid[i][j]==0){
                q.offer(new int[]{i,j});
            }
        }
      }
            int row[]={-1,1,0,0};
            int col[]={0,0,-1,1};
            while(!q.isEmpty()){
                int curr[]=q.poll();
                int r=curr[0];
                int c=curr[1];
                for(int k=0;k<4;k++){
                    int newrow=r+row[k];
                    int newcol=c+col[k];
                    if(newrow >= 0 && newrow < grid.length && newcol >= 0 && newcol < grid[0].length && grid[newrow][newcol] == Integer.MAX_VALUE) {

grid[newrow][newcol]=grid[r][c]+1;
q.offer(new int[]{newrow,newcol});
}
                }
            }
      }  
    }
