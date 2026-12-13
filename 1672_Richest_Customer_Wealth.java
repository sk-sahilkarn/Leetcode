class Solution {
    public int maximumWealth(int[][] accounts) {
        int m = accounts.length;
        int n = accounts[0].length;
        int i=0;
        int j=0;
        int [] sum = new int[m];
        while(i<m & j<n){
            sum[i] = sum[i]+accounts[i][j];
            j++;
            if(j==n){
               j=0;
               i++;
            }
        }
        i=0;
        int richest = sum[0];
        while(i<m){
            if(sum[i]>richest){
                richest=sum[i];
            }
            i++;
        }
    return richest;    
    }
}
