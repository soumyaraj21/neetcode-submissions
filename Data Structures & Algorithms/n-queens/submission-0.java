class Solution {
    public List<List<String>> solveNQueens(int n) {
    List<List<String>> result = new ArrayList<>();
    char[][] board = new char[n][n];
    for(int i = 0; i < n; i++) {
        Arrays.fill(board[i], '.');
    }
    helper(board, 0, n, result);
    return result;
    }
    private void helper(char[][] board, int row, int n,
                    List<List<String>> result) {
    if(row==n){
    List<String> temp = new ArrayList<>();
    for(int i = 0; i < n; i++) {
        temp.add(new String(board[i]));
    }
    result.add(temp);
        return;
    }
    for(int col=0;col<n;col++){
        if(issafe(board,row,col,n)){
            board[row][col]='Q';
            helper(board,row+1,n,result);
            board[row][col]='.';
        }
        }
    }
    private boolean issafe(char[][] board,int row,int col,int n){
        for(int i=0;i<row;i++){
            if(board[i][col]=='Q'){
                return false;
            } 
        }   
            int i= row-1;
            int j=col-1;
            while(i>=0 && j>=0){
                if(board[i][j]=='Q'){
                    return false;
                }
                i--;
                j--;
            }
         i = row - 1;
         j = col + 1;
         while(i >= 0 && j < n) {
         if(board[i][j] == 'Q') {
         return false;
          }
         i--;
         j++;
}
return true;   
    }
}
