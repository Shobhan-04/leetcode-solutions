class Solution {
    public String reverse(String s){
        int n = s.length();
        int left = 0, right = (n - 1);
        char[] chars = s.toCharArray();

        while(left < right){
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;

            left++;
            right--;
        }

        return new String(chars);
    }

    public boolean isSubstringPresent(String s) {
        /*
            Time complexity = O(n^2), 
            Space complexity = O(n) -> Auxiliary space for storing the reverse string.
        */
        
        int n = s.length();
        String revStr = reverse(s); // O(n)

        for(int i = 0; i < n - 1; i++){ // O(n)
            String subStr = s.substring(i, i + 2);
            if(revStr.contains(subStr)){ // O(n)
                return true;
            }
        }

        return false;
    }
}