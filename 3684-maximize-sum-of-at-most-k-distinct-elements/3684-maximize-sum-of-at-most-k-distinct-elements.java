class Solution {
    public int[] maxKDistinct(int[] nums, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the uniqueSet and result array
        */
        
        int n = nums.length;
        TreeSet<Integer> uniqueSet = new TreeSet<>(Collections.reverseOrder());

        for(int i = 0; i < n; i++){
            int num = nums[i];
            uniqueSet.add(num);
        }

        int idx = 0;
        int size = Math.min(k, uniqueSet.size());
        int[] result = new int[size];

        for(int uniqueNum : uniqueSet){
            if(idx == size) break;
            result[idx++] = uniqueNum;
        }

        return result;
    }
}