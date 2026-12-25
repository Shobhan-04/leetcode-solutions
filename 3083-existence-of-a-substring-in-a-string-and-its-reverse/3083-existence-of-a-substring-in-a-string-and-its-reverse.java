class Solution {
    public boolean isSubstringPresent(String s) {
        /*
            Optimal approach :-
                Time complexity = O(n), 
                Space complexity = O(1) -> seenSet stores (26 * 26) = 676 letters.
        */
        
        int n = s.length();
        HashSet<String> seenSet = new HashSet<>();

        for(int i = 0; i < n - 1; i++){ // O(n)
            char sCh = s.charAt(i), sNextCh = s.charAt(i + 1);

            String subStr = "" + sCh + sNextCh;
            String revSubStr = "" + sNextCh + sCh;

            seenSet.add(subStr);

            if(seenSet.contains(revSubStr)) return true;
        }

        return false;
    }
}