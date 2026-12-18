class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;
        int [] nums3 = new int[1000];
        int j=0;
        HashSet<Integer> set = new HashSet<>();  // Creat set.
        HashSet<Integer> set1 = new HashSet<>();

        for(int i=0; i<n1; i++){
            set.add(nums1[i]);
        }
        for(int i=0; i<n2; i++){
            if(set.contains(nums2[i])){
                nums3[j++] = nums2[i];
            }
        }
        int [] result = Arrays.copyOf(nums3, j);

        for(int i=0; i<j; i++){
            set1.add(result[i]);
        }

        int [] arr = new int[set1.size()];
        int i=0;
        for(Integer num : set1){     //Store set value in array one by one .
            arr[i++] = num;
        }
        
        return arr;
        }
}
