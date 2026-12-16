class Solution {
    public boolean isAlienSorted(String[] words, String order) {
      int rank[]=new int[26];
      for(int i=0;i<26;i++){
        rank[order.charAt(i)-'a']=i;
      }  
      for(int i=0;i<words.length-1;i++){
      String first=words[i];
      String second=words[i+1];
      boolean diff=false;
      for(int j=0;j<Math.min(first.length(),second.length());j++){
        if(first.charAt(j)==second.charAt(j)){
            continue;
        }
        else if(rank[first.charAt(j)-'a'] > rank[second.charAt(j)-'a']){
return false;
        }
        else{
            diff=true;
            break;
        }
      }
        if(!diff && first.length()>second.length()){
            return false;
        }
      }
return true;
    }
}