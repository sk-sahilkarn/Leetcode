class Solution {
    public int maxSubArray(int[] nums) {
        int n = nums.length;
        int largest_sum = -10000;
        int c_sum = 0;

        for(int i=0; i<n; i++){
            c_sum = c_sum + nums[i];
            if(c_sum > largest_sum){
                largest_sum = c_sum;
            }
            if(c_sum<0){
                c_sum=0;
            }
        }   
    return largest_sum;
    }
}
