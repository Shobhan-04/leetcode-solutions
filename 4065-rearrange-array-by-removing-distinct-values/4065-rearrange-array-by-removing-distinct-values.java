class Solution {
    public int[] rearrangeArray(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the result array.
        */
        
        int n = nums.length;
        int[] result = new int[n];
        TreeMap<Integer, Integer> countMap = new TreeMap<>(); // TreeMap is used to store the keys in ascending order of their sorting.

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];
            countMap.put(num, countMap.getOrDefault(num, 0) + 1);
        }

        int idx = 0;

        // Repeating until all elements are placed :-
        while(idx < n){
            for(Map.Entry<Integer, Integer> entry : countMap.entrySet()){
                int key = entry.getKey(), count = entry.getValue();

                if(count > 0){
                    result[idx++] = key;
                    countMap.put(key, count - 1);
                }
            }
        }

        return result;
    }
}