class Solution {
    public boolean makeEqual(String[] words) {
        /*
            Time complexity = O(n * m), 
            Space complexity = O(26) = O(1) 
        */
        
        int n = words.length;
        int[] freqArr = new int[26];

        for(int i = 0; i < n; i++){
            String word_i = words[i];
            int m = word_i.length();

            for(int j = 0; j < m; j++){
                char word_iCh = word_i.charAt(j);
                freqArr[word_iCh - 'a']++;
            }
        }

        for(int freqCount : freqArr){
            if(freqCount % n != 0){
                return false;
            }
        }

        return true;
    }
}