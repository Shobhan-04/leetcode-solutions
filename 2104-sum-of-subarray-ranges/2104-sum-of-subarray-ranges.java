class Solution {
    public long subArrayRanges(int[] nums) {
        /*
            Brute Force Approach :-
                Time complexity = O(n^2), 
                Space complexity = O(1)
        */
        
        int n = nums.length;
        long sumOfAllSubarrays = 0, range = 0;
        int i = 0;

        while(i < n){
            int numI = nums[i];
            long largest = numI, smallest = numI;

            int j = i;
            
            while(j < n){
                int numJ = nums[j];
                
                if(numJ > largest) largest = numJ;
                else if(numJ < smallest) smallest = numJ;
                range = (largest - smallest);
                sumOfAllSubarrays += range;

                j++;
            }

            i++;
        }

        return sumOfAllSubarrays;
    }
}