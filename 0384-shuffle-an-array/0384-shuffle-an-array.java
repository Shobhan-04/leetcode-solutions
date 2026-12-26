class Solution {
    int n; // Instance variable
    int[] originalNums; // Instance array.

    public Solution(int[] nums) { //  Initializes the object with the integer array nums.
        originalNums = nums.clone(); // clone the nums into the originalNums.
        n = originalNums.length;
    }
    
    public int[] reset() { // Resets the array to its original configuration and returns it.
        return(originalNums.clone()); // Returning the clone of the origninalNums.
    }
    
    public int[] shuffle() { // Returns a random shuffling of the array.
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> For the originalNums array.
        */

        int[] shuffleNums = originalNums.clone(); // cloning the originalNums into shufflenNums array.
        int leftSize = n;

        for(int i = (n - 1); i >= 0; i--){ // Iterate backwards
            int j = (int) (Math.random() * leftSize); // Pick a random index j from the remaining unshuffled position.

            // Swap the index i and index j in the shuffleNums array :-
            int temp = shuffleNums[i];
            shuffleNums[i] = shuffleNums[j];
            shuffleNums[j] = temp;
 
            leftSize--; // move towards right.
        }

        return shuffleNums;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(nums);
 * int[] param_1 = obj.reset();
 * int[] param_2 = obj.shuffle();
 */