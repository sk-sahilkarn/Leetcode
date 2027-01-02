class Solution {
    public int secondHighest(String s) {
        int n = s.length();
        HashSet<Integer> set = new HashSet<>();
        int value=0;
        
        for(int i=0; i<n; i++){
            if(s.charAt(i)>='0' && s.charAt(i)<='9'){
                value =s.charAt(i)-'0';
                set.add(value);
            }
        }

        int k=set.size();
        int [] arr = new int[k];
        int i=0;

        for(int num : set){
            arr[i++]=num;
        }

        Arrays.sort(arr);  
        if(k>2){
            return arr[k-2];
        }
        else if(k==2){
            return arr[0];
        }
        else{
            return -1;
        }
    }
}
