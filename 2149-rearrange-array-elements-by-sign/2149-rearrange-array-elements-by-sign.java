class Solution {
    public int[] rearrangeArray(int[] nums){
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for posArr, negArr, result.
        */
        
        int n = nums.length;
       
        List<Integer> posArr = new ArrayList<>();
        List<Integer> negArr = new ArrayList<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];

            if(num >= 0) posArr.add(num);
            else if(num < 0) negArr.add(num);
        }

        int resIdx = 0, i = 0, j = 0;
        int[] result = new int[n];

        while(i < posArr.size() && j < negArr.size()){
            result[resIdx++] = posArr.get(i++);
            result[resIdx++] = negArr.get(j++);
        } 

        while(i < posArr.size()){
            result[resIdx++] = posArr.get(i++);
        }

        while(j < negArr.size()){
            result[resIdx++] = negArr.get(j++);
        }

        return result;
    }
}