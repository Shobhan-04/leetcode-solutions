class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = nums.length;
        int[] result = new int[2];
        Arrays.fill(result, -1);

        TreeMap<Integer, Integer> freqMap = new TreeMap<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        int minKey = Integer.MAX_VALUE, maxValue = Integer.MIN_VALUE;
        int x = freqMap.firstKey();
        int freqX = freqMap.get(x);

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int key = entry.getKey(), value = entry.getValue();

            if(key > x && value != freqX){
                result[0] = x;
                result[1] = key;
                break;
            }
        }

        return result;
    }
}