class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> result=new ArrayList<>();
        List<Integer> current=new ArrayList<>();
        boolean[] used=new boolean[nums.length];
        helper(nums,result,current,used);
        return result;
    }
    public void helper(int[] nums, List<List<Integer>> result,List<Integer> current, boolean[] used){
        if(current.size()==nums.length){
            result.add(new ArrayList<>(current));
            return;
        }
        for(int i=0;i<nums.length;i++){
            if(used[i]){
                continue;
            }
            used[i]=true;
            current.add(nums[i]);
            helper(nums,result,current,used);
            current.remove(current.size()-1);
            used[i]=false;
        }
    }
}
