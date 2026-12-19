class Solution {
    public void solve(char[][] board) {
        int m=board.length;
        int n=board[0].length;
        Queue<int[]> q=new LinkedList<>();
        for(int j=0;j<n;j++){
            if(board[0][j]=='O'){
                q.offer(new int[]{0,j});
                board[0][j]='#';
            }
            if(board[m-1][j]=='O'){
                q.offer(new int[]{m-1,j});
                board[m-1][j]='#';
            }
        }
        for(int i=0;i<m;i++){
            if(board[i][0]=='O'){
                q.offer(new int[]{i,0});
                board[i][0]='#';
            }
            if(board[i][n-1]=='O'){
                q.offer(new int[]{i,n-1});
                board[i][n-1]='#';
            }
        }
        int dr[]={-1,1,0,0};
        int dc[]={0,0,-1,1};
        while(!q.isEmpty()){
            int cell[]=q.poll();
            int r=cell[0];
            int c=cell[1];
            for(int i=0;i<4;i++){
                int nr=r+dr[i];
                int nc=c+dc[i];
                if(nr>=0 && nr<m && nc>=0 && nc<n && board[nr][nc]=='O'){
                    q.offer(new int[]{nr,nc});
                    board[nr][nc]='#';
                }
            }
        }
            for(int i=0;i<m;i++){
                for(int j=0;j<n;j++){
                    if(board[i][j]=='#'){
                        board[i][j]='O';
                    }
                    else if(board[i][j]=='O'){
                        board[i][j]='X';
                    }

                }
            }
        }  
    }

