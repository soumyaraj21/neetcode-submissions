class WordDictionary {
TrieNode root;
    public WordDictionary() {
        root=new TrieNode();
    }
    class TrieNode{
        TrieNode children[]=new TrieNode[26];
        boolean isEnd=false;
    }

    public void addWord(String word) {
        TrieNode current=root;
        for(int i=0;i<word.length();i++){
            int index=word.charAt(i)-'a';
            if(current.children[index]==null){
                current.children[index]=new TrieNode();
            }
            current=current.children[index];
        }
        current.isEnd=true;
    }

    public boolean search(String word) {
        return helper(root,word,0);
    }
   private boolean helper(TrieNode root,String word,int index){
    TrieNode current=root;
    if(index==word.length()){
        return current.isEnd;
    }
    if(word.charAt(index)!='.'){
        int childi=word.charAt(index)-'a';
        if(current.children[childi]==null){
            return false;
        }
         return helper(current.children[childi],word,index+1);
    }
            for(int i=0;i<26;i++){
                if(current.children[i]!=null){
                if (helper(current.children[i],word,index+1)){
      return true;
    }
   } 
   }
        return false;
   }
}
