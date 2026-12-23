class Solution {
    public String rearrangeString(String s, char x, char y) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the middleChars and result.
        */
        
        int n = s.length();
        StringBuilder middleChars = new StringBuilder();
        int countX = 0, countY = 0;

        for(int i = 0; i < n; i++){
            char sCh = s.charAt(i);

            if(sCh == x) countX++;
            else if(sCh == y) countY++;
            else if(sCh != x && sCh != y) middleChars.append(sCh);
        }

        StringBuilder result = new StringBuilder();

        // Every occurrence of y appears before every occurrence of x in result.
        for(int i = 0; i < countY; i++){
            result.append(y);
        }

        result.append(middleChars);
        
        for(int i = 0; i < countX; i++){
            result.append(x);
        }

        return result.toString();
    }
}