class Solution {
    public List<List<String>> partition(String s) {
        List<List<String>> result=new ArrayList<>();
        List<String> current=new ArrayList<>();
        helper(s,0,result,current);
        return result;      
    }
    private void helper(String s,int start,List<List<String>> result,List<String> current){
        if(start==s.length()){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=start;i<s.length();i++){
            if(isPalindrome(s,start,i)){
                current.add(s.substring(start,i+1));
                helper(s,i+1,result,current);
                current.remove(current.size()-1);
            }
        }
    }
    private boolean isPalindrome(String s,int left,int right){
        while(left<right){
            if(s.charAt(left)!=s.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;
    }
}
