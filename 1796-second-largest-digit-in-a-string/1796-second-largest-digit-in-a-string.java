class Solution {
    public int secondHighest(String s) {
        /* 
            Time complexity = O(n), 
            Space complexity = O(1) 
        */

        int n = s.length();
        HashSet<Character> numSet = new HashSet<>(); 

        for(int i = 0; i < n; i++){
            char sCh = s.charAt(i);
            if(Character.isDigit(sCh)) numSet.add(sCh);
        }

        int largest = -1, secondLargest = -1;

        for(char numCh : numSet){
            int num = (numCh - '0');

            if(num > largest){
                secondLargest = largest;
                largest = num;
            }else if(num > secondLargest){
                secondLargest = num;
            }
        }

        return secondLargest;
    }
}