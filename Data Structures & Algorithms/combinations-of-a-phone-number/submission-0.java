class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> result=new ArrayList<>();
        if(digits.length()==0){
            return result;
        }
        String map[]={"", "", "abc", "def", "ghi",
        "jkl", "mno", "pqrs", "tuv", "wxyz"};
        StringBuilder current=new StringBuilder();
        helper(digits,0,current,result,map);
        return result;
    }
    private void helper(String digits,int index, StringBuilder current,
     List<String> result,String[] map){
        if(index==digits.length()){
            result.add(current.toString());
            return;
        }
        int digit=digits.charAt(index)-'0';
        String letters=map[digit];
        for(int i=0;i<letters.length();i++){
            char ch=letters.charAt(i);
            current.append(ch);
            helper(digits,index+1,current,result,map);
            current.deleteCharAt(current.length() - 1);
        }

     }
}
