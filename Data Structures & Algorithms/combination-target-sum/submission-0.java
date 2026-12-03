class Solution {
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        helper(0,nums,target,current,result);
        return result;
    }
    private void helper(int index,int[] nums, int target, List<Integer> current, List<List<Integer>> result){
        if(target==0){
            result.add(new ArrayList<>(current));
            return;
        }
        if(target<0 || index==nums.length){
            return;
        }
        current.add(nums[index]);
        helper(index,nums,target-nums[index],current,result);
        current.remove(current.size()-1);
        helper(index+1,nums,target,current,result);
    }
}
