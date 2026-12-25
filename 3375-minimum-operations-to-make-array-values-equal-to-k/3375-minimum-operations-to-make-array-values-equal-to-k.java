class Solution {
    public int minOperations(int[] nums, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the uniqueSet.
        */
        
        int n = nums.length;
        int minNumOfOps = Integer.MAX_VALUE;
        HashSet<Integer> uniqueSet = new HashSet<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            if(num < k) return -1;
            if(num > k) uniqueSet.add(num);
        }

        minNumOfOps = uniqueSet.size();

        return minNumOfOps;
    }
}