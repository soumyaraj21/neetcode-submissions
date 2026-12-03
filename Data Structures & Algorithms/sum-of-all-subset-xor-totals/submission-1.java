class Solution {
    int sum=0;
    public int subsetXORSum(int[] nums) {
        helper(0,0,nums);
        return sum;
    }
    private void helper(int index,int curxor,int[] nums){
        if(index==nums.length){
            sum+=curxor;
            return;
        }
        helper(index+1,curxor^nums[index],nums);
        helper(index+1,curxor,nums);
    }
}