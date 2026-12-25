class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freqMap.
        */
        
        int n = nums.length;
        int xorOfNums = 0;
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int num = entry.getKey(), countFreq = entry.getValue();
            
            if(countFreq == 2){
                xorOfNums ^= num;
            }
        }

        return xorOfNums;
    }
}