class Solution {
    class TrieNode{
        TrieNode children[]=new TrieNode[26];
        boolean isWord;
        String word;
    }
    public void insert(String word,TrieNode root){
        TrieNode node=root;
        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(node.children[index]==null){
                node.children[index]=new TrieNode();
            }
            node=node.children[index];
        }
        node.isWord=true;
        node.word=word;
    }
    public List<String> findWords(char[][] board, String[] words) {
        TrieNode root=new TrieNode();
        for(String word:words){
            insert(word,root);
        }
        List<String> result=new ArrayList<>();
        for(int i=0;i<board.length;i++){
            for(int j=0;j<board[0].length;j++){
                dfs(board,i,j,root,result);
            }
        }
          return result;
    }
    private void dfs(char [][] board,int i,int j,TrieNode node,List<String> result){
        if (i < 0 || j < 0 || i >= board.length || j >= board[0].length) {
    return;
}
if(board[i][j]=='#'){
    return;
}
char ch=board[i][j];
TrieNode next=node.children[ch - 'a'];
if(next==null){
    return;
}
if(next.word!=null){
    result.add(next.word);
    next.word=null;
}
char temp=board[i][j];
board[i][j]='#';
dfs(board, i - 1, j, next, result);
dfs(board, i + 1, j, next, result); 
dfs(board, i, j - 1, next, result); 
dfs(board, i, j + 1, next, result);
board[i][j]=temp;
    }
}
