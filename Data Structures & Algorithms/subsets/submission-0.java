
class Solution {
    public List<List<Integer>> subsets(int[] nums) {
     List<List<Integer>> result=new ArrayList<>();
     List<Integer> current=new ArrayList<>();
     helper(0,nums,current,result);
     return result;
    }
    private void helper(int index, int[] nums,List<Integer> current, List<List<Integer>> result){
        if(index==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        current.add(nums[index]);
        helper(index+1,nums,current,result);
        current.remove(current.size()-1);
        helper(index+1,nums,current,result);
    }
}