class Solution {
    public String decodeMessage(String key, String message) {
        /*
            Time complexity = O(m + n), 
            Space complexity = O(n) -> Auxiliary space for the plainText and charMap.
        */
        
        int m = key.length(), n = message.length();

        StringBuilder plainText = new StringBuilder();
        HashMap<Character, Character> charMap = new HashMap<>();

        char decodedChar = 'a';

        for(int i = 0; i < m; i++){ // O(m)
            char keyCh = key.charAt(i);

            if(keyCh != ' ' && !charMap.containsKey(keyCh)){
                charMap.put(keyCh, decodedChar);
                decodedChar++;
            }
        }

        for(int i = 0; i < n; i++){ // O(n)
            char messageCh = message.charAt(i);

            if(messageCh == ' ') plainText.append(' ');
            else if(messageCh != ' ') plainText.append(charMap.get(messageCh));
        }

        return plainText.toString();
    }
}