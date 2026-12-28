class Solution {
    public String largestOddNumber(String num) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = num.length();

        int i = (n - 1);
        StringBuilder largestOddString = new StringBuilder();

        // Base case :-
        if(num.charAt(n - 1) % 2 != 0) return num;

        while(i >= 0){ // Backward iteration
            char numCh = num.charAt(i);
            int numInt = (numCh - '0');

            if(numInt % 2 != 0) return num.substring(0, i + 1);

            i--;
        }

        return "";
    }
}