class Solution {
    public int countEqualAdjacentPairs(String str){
        int n = str.length();
        int countAdjacentPairs = 0;

        for(int i = 0; i < n - 1; i++){ // O(n)
            char strCh = str.charAt(i);
            char strNextCh = str.charAt(i + 1);

            if(strCh == strNextCh) countAdjacentPairs++;
        } 

        return countAdjacentPairs;
    }

    public List<String> getFilteredRotations(String s, int k){
        int n = s.length();
        List<String> equalAdjacentStrsList = new ArrayList<>();

        for(int i = 0; i < n; i++){ // O(n)
            String rotatedString = s.substring(i) + s.substring(0, i);
            int score = countEqualAdjacentPairs(rotatedString); // O(n)

            if(score == k) {
                equalAdjacentStrsList.add(rotatedString);
            }
        }

        return equalAdjacentStrsList;
    }

    public int countRotations(String s, int k) {
        /*
            Time complexity = O(n^2), 
            Space complexity = O(n^2) -> Auxiliary space for the equalAdjacentStrsList where there is n strings and O(n) strings per character => O(n * n) = O(n^2).
        */
        
        List<String> equalAdjacentStrsList = getFilteredRotations(s, k);
        int rotationsCount = equalAdjacentStrsList.size();
        return rotationsCount;
    }
}