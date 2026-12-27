class Solution {
    public int finalValueAfterOperations(String[] operations) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = operations.length;
        int X = 0;
        int finalValueOfX = 0;

        for(int i = 0; i < n; i++){ // O(n)
            String operation = operations[i];

            if(operation.equals("X++") || operation.equals("++X")) X++;
            else if(operation.equals("X--") || operation.equals("--X")) X--;
        }

        finalValueOfX = X;

        return finalValueOfX;
    }
}