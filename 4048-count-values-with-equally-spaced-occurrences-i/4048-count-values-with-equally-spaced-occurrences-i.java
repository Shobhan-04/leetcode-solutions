class Solution {
    public int countSpecialIntegers(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for indexMap.
        */
        
        int n = nums.length;
        HashMap<Integer, ArrayList<Integer>> indexMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            indexMap.putIfAbsent(num, new ArrayList<>());
            indexMap.get(num).add(i);
        }

        int equallySpacedValuesCount = 0;

        for(Map.Entry<Integer, ArrayList<Integer>> entry : indexMap.entrySet()){
            int key = entry.getKey();
            ArrayList<Integer> indexes = entry.getValue();
            int m = indexes.size();

            if(m == 3){
                if(indexes.get(1) - indexes.get(0) == indexes.get(2) - indexes.get(1)){
                    equallySpacedValuesCount++;
                }
            }
        }

        return equallySpacedValuesCount;
    }
}