class Solution {
    public int countValidPrefixes(String s) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = s.length();
        int validPrefixesCount = 0;
        int onesCount = 0, zerosCount = 0;

        for(int i = 0; i < n; i++){ // O(n)
            char sCh = s.charAt(i);
            
            if(sCh == '0') zerosCount++;
            else if(sCh == '1') onesCount++;

            // String is considered alternating if no two adjacent characters are equal :-
            if(Math.abs(zerosCount - onesCount) <= 1){
                validPrefixesCount++;
            }
        }

        return validPrefixesCount;
    }
}