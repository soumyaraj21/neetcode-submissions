class Solution {
    public boolean makesquare(int[] matchsticks) {
        int sum=0;
        for(int i=0;i<matchsticks.length;i++){
            sum=sum+matchsticks[i];
        }
        if(sum%4!=0){
            return false;
        }
        int target=sum/4;
        Arrays.sort(matchsticks);
        int sides[]=new int[4];
       return helper(matchsticks,matchsticks.length - 1,sides,target);
    }
    private boolean helper(int[] matchsticks,int index,int sides[],int target){
        if(index<0){
            return true;
        }
        int stick=matchsticks[index];
        for(int i=0;i<4;i++){
            if(sides[i]+stick<=target){
                sides[i]+=stick;
                if(helper(matchsticks,index-1,sides,target)){
                    return true;
                }
                sides[i]-=stick;
            }
        }
        return false;

    }
}