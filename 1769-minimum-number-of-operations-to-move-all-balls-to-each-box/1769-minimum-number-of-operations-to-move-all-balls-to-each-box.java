class Solution {
    public int[] minOperations(String boxes) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the resultant answer array.
        */
        
        int n = boxes.length();
        int moves = 0, balls = 0;
        int[] answer = new int[n];
        Arrays.fill(answer, 0);

        for(int i = 0; i < n; i++){ // 1st pass :- left to right pass.
            char box = boxes.charAt(i);
            answer[i] += moves;

            if(box == '1'){
                balls++;
            }
            
            moves += balls;
        }

        balls = 0;
        moves = 0;

        for(int i = (n - 1); i >= 0; i--){ // 2nd pass :- right to left pass.
            char box = boxes.charAt(i);
            answer[i] += moves;

            if(box == '1'){
                balls++;
            }
            
            moves += balls;
        }

        return answer;
    }
}