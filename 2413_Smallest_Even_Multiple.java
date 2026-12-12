class Solution {
    public int smallestEvenMultiple(int n) {
        int x;
        if(n%2==0){
            x=n;
            return x;
        }
        else{
            x = n*2;
            return x;
        }
    }
}
