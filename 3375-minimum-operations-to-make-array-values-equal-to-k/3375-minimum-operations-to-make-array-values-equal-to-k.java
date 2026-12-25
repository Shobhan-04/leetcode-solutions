class Solution {
    public int minOperations(int[] nums, int k) {
        /*
            Optimal approach :-
                Time complexity = O(n), 
                Space complexity = O(1)
        */
        
        int n = nums.length;
        int minNumOfOps = 0;
        boolean[] seenArr = new boolean[101];

        for(int i = 0; i < n; i++){
            int num = nums[i];
            if(num < k) return -1;
            if(num > k && !seenArr[num]){
                seenArr[num] = true;
                minNumOfOps++;
            }
        }

        return minNumOfOps;
    }
}