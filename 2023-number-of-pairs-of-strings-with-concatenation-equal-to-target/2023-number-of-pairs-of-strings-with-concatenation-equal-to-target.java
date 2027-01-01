class Solution {
    public int numOfPairs(String[] nums, String target) {
        /*
            Time complexity = O(n^2 * m), m is the length of the target.
            Space complexity = O(m) -> Auxiliary space for (numStrI + numStrJ).
        */
        
        int n = nums.length;
        int numOfPairsOfIndices = 0;

        for(int i = 0; i < n; i++){ // O(n)
            String numStrI = nums[i];

            for(int j = (i + 1); j < n; j++){ // O(n)
                String numStrJ = nums[j];

                if((numStrI + numStrJ).equals(target)) numOfPairsOfIndices++;
                if((numStrJ + numStrI).equals(target)) numOfPairsOfIndices++;
            }
        }

        return numOfPairsOfIndices;
    }
}