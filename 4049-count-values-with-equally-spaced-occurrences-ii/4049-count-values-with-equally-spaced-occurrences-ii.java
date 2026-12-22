class Solution {
    public int countSpecialIntegers(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for index_dict.
        */
        
        int n = nums.length;
        HashMap<Integer, ArrayList<Integer>> indexMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            indexMap.putIfAbsent(num, new ArrayList<>());
            indexMap.get(num).add(i);
        }

        int distinctSpecialIntegers = 0;

        for(Map.Entry<Integer, ArrayList<Integer>> entry : indexMap.entrySet()){
            int key = entry.getKey();
            ArrayList<Integer> indexes = entry.getValue();

            int m = indexes.size();

            if(m >= 3){
                int j = 0;
                int step = indexes.get(1) - indexes.get(0);

                while(j < (m - 1) && indexes.get(j + 1) - indexes.get(j) == step){
                    j++;
                }

                if(j == (m - 1)){
                    distinctSpecialIntegers++;
                }
            }
        }

        return distinctSpecialIntegers;
    }
}