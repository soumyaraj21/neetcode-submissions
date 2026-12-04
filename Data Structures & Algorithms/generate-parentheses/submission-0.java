class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        String current="";
        helper(n,0,0,current,result);
            return result;   
    }
    private void helper(int n,int open,int close, String current,List<String> result){
        if(open==n && close==n){
            result.add(current);
            return;
        }
        if(open<n){
            helper(n,open+1,close,current+'(',result);
        }
        if(close<open){
             helper(n,open,close+1,current+')',result);
        }

    }
}
