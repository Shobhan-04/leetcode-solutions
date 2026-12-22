class Solution {
    public int minDeletion(String s, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(26) = O(1)
        */
        
        int n = s.length();
        int[] freqArr = new int[26];

        for(int i = 0; i < n; i++){
            char sCh = s.charAt(i);
            freqArr[sCh - 'a']++;
        }

        Arrays.sort(freqArr);
        int minDeletions = 0;

        for(int j = 0; j < (26 - k); j++){
            minDeletions += freqArr[j];
        }

        return minDeletions;
    }
}