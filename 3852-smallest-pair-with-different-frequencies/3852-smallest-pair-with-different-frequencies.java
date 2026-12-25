class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freq_dict.
        */
        
        int n = nums.length;

        TreeMap<Integer, Integer> freqMap = new TreeMap<>();

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int x = freqMap.firstKey(); // Extract the first key from the freqMap.
        int freqX = freqMap.get(x); // Get the value that corresponds to the first key.

        int y = Integer.MAX_VALUE;

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int num = entry.getKey(), count = entry.getValue();

            if(count != freqX && num < y){
                y = num;
            }
        }

        return(y == Integer.MAX_VALUE ? new int[]{-1, -1} : new int[]{x, y});
    }
}