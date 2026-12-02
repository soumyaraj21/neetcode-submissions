class Solution {
    class TrieNode{
        TrieNode children[]=new TrieNode[26];
        boolean isWord;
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
    }
    public int minExtraChar(String s, String[] dictionary) {
       TrieNode root=new TrieNode();
       for(String word:dictionary){
        insert(word,root);
       }
       int dp[]=new int[s.length()];
       Arrays.fill(dp,-1);
       return helper(0,s,root,dp);
        }
        private int helper(int i,String s,TrieNode root,int dp[]){
            if(i==s.length()){
                return 0;
            }
            if(dp[i]!=-1){
                return dp[i];
            }
            int result=1+helper(i+1,s,root,dp);
        TrieNode node= root;
        for(int j=i;j<s.length();j++){
            int index=s.charAt(j)-'a';
            if(node.children[index]==null){
                break;
            }
            node=node.children[index];
            if(node.isWord){
                result=Math.min(result,helper(j+1,s,root,dp));
            }
        }
        dp[i]=result;
        return result;
        }
}