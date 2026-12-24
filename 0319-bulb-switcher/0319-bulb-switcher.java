class Solution {
    public int bulbSwitch(int n) {
        /*
            Time complexity = O(1), 
            Space complexity = O(1)
        */
        
        if(n == 0) return 0;
        if(n == 1) return 1;

        return((int) Math.sqrt(n));
    }
}