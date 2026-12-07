class Solution {
    public int totalNQueens(int n) {
        char board[][]=new char[n][n];
        for(int i=0;i<n;i++){
            Arrays.fill(board[i],'.');
        }
        return helper(board,0,n); 
    }
    private int helper(char[][] board,int row,int n){
        if(row==n){
            return 1;
        }
        int count=0;
        for(int col=0;col<n;col++){
            if(isSafe(board,row,col,n)){
                board[row][col]='Q';
                count+=helper(board,row+1,n);
                board[row][col]='.';
            }
        }
            return count;
    }
    private boolean isSafe(char[][] board,int row,int col,int n){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q'){
                return false;
            }
        }
           
           int i = row - 1;
    int j = col -1;

    while(i >= 0 && j>=0) {
        if(board[i][j] == 'Q') {
            return false;
        }
        i--;
        j--;
    }
    i = row - 1;
    j = col + 1;
        while(i>=0 && j<n) {
            if(board[i][j]=='Q'){
                return false;
            }
            i--;
            j++;
    }
    return true;
    }
}