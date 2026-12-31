class Solution {
    public long countCompleteDayPairs(int[] hours) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for completeDayMap.
        */

        int n = hours.length;
        long completeDayPairsCount = 0;
        HashMap<Integer, Integer> completeDayMap = new HashMap<>();

        for(int i = 0; i < n; i++){ // O(n)
            int hour = hours[i];
            int completeDay = (hour % 24);
            int needed = (24 - completeDay) % 24;

            completeDayPairsCount += (long) completeDayMap.getOrDefault(needed, 0);
            completeDayMap.put(completeDay, completeDayMap.getOrDefault(completeDay, 0) + 1);
        }

        return completeDayPairsCount;
    }
}