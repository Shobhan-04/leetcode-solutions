class Solution {
    public boolean isAdjacentDiffAtMostTwo(String s) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = s.length();

        for(int i = 0; i < n - 1; i++){
            char sCh = s.charAt(i);
            int sNum = (sCh - '0');
            char nextCh = s.charAt(i + 1);
            int nextNum = (nextCh - '0');

            if(Math.abs(sNum - nextNum) > 2) return false;
        }

        return true;
    }
}