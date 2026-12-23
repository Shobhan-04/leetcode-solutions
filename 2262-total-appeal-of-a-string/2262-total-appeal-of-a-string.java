class Solution {
    public long appealSum(String s) {
        /*
            Contribution of a character possible in how many substrings :-

                For (i = 1) : 'b' :- ["ab", "abc", "abcb", "b", "bc", "bcb"];
                For (i = 3) : 'b' :- ["abcb", "bcb", "cb", "b"] -> Duplicates : "abcb" and "bcb".

            Time complexity = O(n), 
            Space complexity = O(26) = O(1) 
        */
        
        int n = s.length();
        long totalAppeal = 0;
        int[] lastAppearanceCharArr = new int[26];
        Arrays.fill(lastAppearanceCharArr, -1);

        for(int i = 0; i < n; i++){ // O(n)
            char sCh = s.charAt(i);

            int idx = (sCh - 'a');
            int lastIndex = lastAppearanceCharArr[idx];
            totalAppeal += (long) (i - lastIndex) * (n - i);
            lastAppearanceCharArr[idx] = i;
        }

        return totalAppeal;
    }
}