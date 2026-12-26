class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        /*
            Time complexity = O(n log(n)) + O(n)  = O(n log(n)), 
            Space complexity = O(log(n)) -> Auxiliary space used for sorting.   
        */

        // Sorting in descending order :-
        Arrays.sort(boxTypes, (a, b) -> Integer.compare(b[1], a[1]));
        int maxTotalUnits = 0;

        for(int[] boxType : boxTypes){ // O(n)
            int numberOfBoxes = boxType[0];
            int numberOfUnitsPerBox = boxType[1];

            int boxesToTake = Math.min(truckSize, numberOfBoxes);

            maxTotalUnits += (boxesToTake * numberOfUnitsPerBox);
            truckSize -= boxesToTake;

            if(truckSize == 0) break;
        }

        return maxTotalUnits;
    }
}