class Solution {
    public boolean isPrefixString(String s, String[] words) {
        /*
            Time complexity = O(m + n), 
            Space complexity = O(1)
        */

        int m = s.length();
        int i = 0;

        for(String word : words){ // O(m)
            int n = word.length();

            for(int j = 0; j < n; j++){ // O(n)
                if(i < m && word.charAt(j) == s.charAt(i)) i++;
                else return false;
            }

            if(i == m) return true;
        }

        return false;
    }
}