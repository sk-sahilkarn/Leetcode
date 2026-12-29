class Solution {
    public boolean canAliceWin(int[] nums) {
        int n = nums.length;
        int sum_s=0;
        int sum_d=0;

        for(int i=0; i<n; i++){
            if(nums[i]/10==0){
                sum_s=sum_s+nums[i];
            }
            else{
                sum_d=sum_d+nums[i];
            }
        }
        if(sum_s==sum_d){
            return false;
        }
        else{
            return true;
        }
        
    }
}