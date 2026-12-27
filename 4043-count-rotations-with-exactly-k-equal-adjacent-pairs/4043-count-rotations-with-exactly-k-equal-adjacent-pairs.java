class Solution {
    public int countRotations(String s, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the equalAdjacentStrsList.
        */
        
        int n = s.length();
        if(n <= k) return(k == 0) ? n : 0;

        int currentScore = 0;

        // Counting equal adjacent pairs :-
        for(int i = 0; i < n - 1; i++){
            char sCh = s.charAt(i), sNextCh = s.charAt(i + 1);
            if(sCh == sNextCh) currentScore++;
        }

        List<Integer> validRotationsIndices = new ArrayList<>();

        for(int i = 0; i < n; i++){
            if(currentScore == k){
                validRotationsIndices.add(i);
            }

            // Pair broken at the front : (s[i] == s[i + 1] % n) :-
            if(s.charAt(i) == s.charAt((i + 1) % n)) currentScore--;

            // New pair formed at the back : (s[i + n - 1] == s[i]) :-
            if(s.charAt((i + n - 1) % n) == s.charAt(i)) currentScore++;
        }

        int rotationsCount = validRotationsIndices.size();
        return rotationsCount;
    }
}