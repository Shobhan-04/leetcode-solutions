class Solution {
    public String trafficSignal(int timer) {
        /*
            Time complexity = O(1), 
            Space complexity = O(1)
        */
        
        String signal = "";

        if(timer == 0) signal = "Green";
        else if(timer == 30) signal = "Orange";
        else if(timer > 30 && timer <= 90) signal = "Red";
        else return "Invalid";

        return signal;
    }
}