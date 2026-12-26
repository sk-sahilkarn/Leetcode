class Solution {
    public int heightChecker(int[] heights) {
        int n = heights.length;
        int [] expected = new int[n];
        int count = 0;

        for(int i=0; i<n; i++){
            expected[i]=heights[i];
        }

        for(int i=0; i<n; i++){
            for(int j=0; j<n-i-1; j++){
                if(expected[j]>expected[j+1]){

                    int temp=expected[j];  // Swap an array
                    expected[j]=expected[j+1];
                    expected[j+1]=temp;
                }
            }
        } 
        for(int i=0; i<n; i++){
            if(expected[i]!=heights[i]){
                count++;
            }
        }      
        return count;
    }
        
}
