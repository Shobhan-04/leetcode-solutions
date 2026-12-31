class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freqMap.
        */
        
        int n = nums.length;
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int[] result = new int[2];
        int idx = 0;

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int elem = entry.getKey(), freqElem = entry.getValue();

            if(freqElem == 2){
                result[idx++] = elem;
            }
        }

        return result;
    }
}