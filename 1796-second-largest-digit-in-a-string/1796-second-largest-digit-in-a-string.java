class Solution {
    public int secondHighest(String s) {
        /* 
            Optimal :-
            
                Time complexity = O(n), 
                Space complexity = O(1) 
        */

        int n = s.length();
        int largest = -1, secondLargest = -1;

        for(int i = 0; i < n; i++){
            char sCh = s.charAt(i);
            if(!Character.isDigit(sCh)) continue;
    
            int sNum = (sCh - '0');

            if(sNum > largest){
                secondLargest = largest;
                largest = sNum;
            }else if(sNum < largest && sNum > secondLargest){
                secondLargest = sNum;
            }
        }

        return secondLargest;
    }
}