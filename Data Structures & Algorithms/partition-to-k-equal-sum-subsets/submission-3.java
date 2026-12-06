class Solution {
    public boolean canPartitionKSubsets(int[] nums, int k) {
        int total=0;
        for(int i=0;i<nums.length;i++){
            total=total+nums[i];
        }
        if(total%k!=0){
            return false;
        }
        int target=total/k;
        Arrays.sort(nums);
        if(nums[nums.length-1]>target){
            return false;
        }
        reverse(nums);

        int sum[]=new int[k];
        return helper(nums,0,sum,target); 
    }
    private boolean helper(int[] nums,int index,int[] sum, int target){
        if(index==nums.length){
            return true;
        }
        int num=nums[index];

        for(int i=0;i<sum.length;i++){
            if(i > 0 && sum[i] == sum[i - 1]) {
                continue;
            }
            if(sum[i]+num<=target){
                sum[i]+=num;
            if(helper(nums,index+1,sum,target)){
                return true;
            }
          sum[i]=sum[i]-num;
            }
              if(sum[i] == 0) {
                break;
            }
        }
        return false;
        }
          private void reverse(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while(left < right) {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;

            left++;
            right--;
        }
    }
}
