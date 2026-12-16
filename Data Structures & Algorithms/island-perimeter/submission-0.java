class Solution {
    public int islandPerimeter(int[][] grid) {
        int peri=0;
        int rowdir[]={-1,1,0,0};
        int coldir[]={0,0,-1,1};
        for(int i=0;i<grid.length;i++){
            for(int j=0;j<grid[i].length;j++){
                if(grid[i][j]==1){
                    for(int k=0;k<4;k++){
            int newrow=i+rowdir[k];
            int newcol=j+coldir[k];
if(newrow < 0 || newrow >= grid.length ||
   newcol < 0 || newcol >= grid[0].length) {
    peri++;
}
else if(grid[newrow][newcol]==0){
    peri++;
}
                    }

                }
            }
        }

      return peri;  
    }
}