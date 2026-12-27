class Solution {
    public String trafficSignal(int timer) {
        String colour;
        if(timer==0){
            colour="Green";
        }
        else if(timer==30){
            colour="Orange";
        }
        else if(timer>30 && timer<=90){
            colour="Red";
        }
        else{
            colour="Invalid";
        }
        
    return colour;
    }
}