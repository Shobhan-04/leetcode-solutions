class Solution {
    public int minTimeToType(String word) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = word.length();
        char curr = 'a';
        int totalSeconds = 0;

        for(int i = 0; i < n; i++){ // O(n)
            char wordCh = word.charAt(i);
            
            int diff = (int) Math.abs(wordCh - curr);
            int MODdiff = (26 - diff);
            int shortestMove = Math.min(diff, MODdiff);

            totalSeconds += (shortestMove + 1);
            curr = wordCh;
        }

        return totalSeconds;
    }
}