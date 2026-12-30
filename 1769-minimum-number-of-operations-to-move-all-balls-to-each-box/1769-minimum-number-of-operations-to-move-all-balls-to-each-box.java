class Solution {
    public int[] minOperations(String boxes) {
       /*
            Brute force appraoch :-
                Time complexity = O(n^2), 
                Space complexity = O(n) -> Auxiliary space for the new array :
        */

        int n = boxes.length();
        int[] answer = new int[n];
        Arrays.fill(answer, 0);

        for(int i = 0; i < n; i++){ // O(n)
            int moves = 0;

            for(int j = 0; j < n; j++){ // O(n)
                char box = boxes.charAt(j);

                if(box == '1') {
                    moves += Math.abs(i - j);
                }

                answer[i] = moves;
            }
        }

        return answer;
    }
}