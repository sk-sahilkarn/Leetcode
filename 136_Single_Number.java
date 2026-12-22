class Solution {
    public int singleNumber(int[] nums) {
        int n = nums.length;
        int res=0;
        HashSet<Integer> set = new HashSet<>();

        for(int i=0; i<n; i++){
            if(set.contains(nums[i])){
                set.remove(nums[i]);
            }
            else{
                set.add(nums[i]);
            }
        }
        for (Integer num : set) {
         res = num;
        }

    return res;
     }
}
