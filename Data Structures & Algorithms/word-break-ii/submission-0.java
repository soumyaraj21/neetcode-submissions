class Solution {
    public List<String> wordBreak(String s, List<String> wordDict) {
        List<String> result = new ArrayList<>();
        helper(s, wordDict, 0, "", result);
        return result;   
    }
    private void helper(String s,List<String> worddict,int start,String current,List<String> result){
        if(start==s.length()){
            result.add(current);
            return;
        }
        for(int end=start;end<s.length();end++){
            String word=s.substring(start,end+1);
            if(worddict.contains(word)){
                String newsen=current.isEmpty()?word:current+" "+word;
                helper(s,worddict,end+1,newsen,result);
            }
        }

    }
}