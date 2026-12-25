class Solution {
    public boolean makeEqual(String[] words) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the HashMap.
        */
        
        int n = words.length;
        HashMap<Character, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            String word_i = words[i];
            int m = word_i.length();

            for(int j = 0; j < m; j++){
                char word_iCh = word_i.charAt(j);
                freqMap.put(word_iCh, freqMap.getOrDefault(word_iCh, 0) + 1);
            }
        }

        for(int freqCount : freqMap.values()){
            if(freqCount % n != 0){
                return false;
            }
        }

        return true;
    }
}