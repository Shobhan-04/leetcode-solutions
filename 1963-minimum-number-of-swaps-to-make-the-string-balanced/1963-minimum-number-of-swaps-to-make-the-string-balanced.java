class Solution {
    public int minSwaps(String s) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the stack.
        */
        
        int n = s.length();
        Stack<Character> stack = new Stack<>();
        int minNumOfSwaps = 0;

        for(int i = 0; i < n; i++){ // O(n)
            char sCh = s.charAt(i);
            if(sCh == '[') stack.push(sCh);
            else if(!stack.isEmpty()) stack.pop(); // Finally, balancing an open bracket with a closing bracket, by popping out the top most element from the stack.
        }

        int m = stack.size();

        minNumOfSwaps = (m + 1) / 2; // Size of the stack denotes, the number of opening brackets in the stack.

        return minNumOfSwaps;
    }
}