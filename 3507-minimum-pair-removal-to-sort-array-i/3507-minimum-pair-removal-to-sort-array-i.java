class Solution {
    public boolean isSorted(int[] nums, int n){
        for(int i = 0; i < n - 1; i++){ // O(n)
            int num = nums[i], nextNum = nums[i + 1];
            if(num > nextNum) return false;
        }

        return true;
    }

    public int minimumPairRemoval(int[] nums) {
        /*
            Time complexity = O(n^2), 
            Space complexity = O(1)
        */
        
        int n = nums.length;
        int minNumOfOps = 0;

        while(isSorted(nums, n) == false){ // O(n)
            int minIdx = 0, minSum = Integer.MAX_VALUE;

            for(int i = 0; i < n - 1; i++){
                int currSum = (nums[i] + nums[i + 1]);

                if(currSum < minSum){
                    minSum = currSum;
                    minIdx = i;
                }
            }

            nums[minIdx] = minSum;

            for(int i = (minIdx + 1); i < (n - 1); i++){
                nums[i] = nums[i + 1];
            }

            n--;
            minNumOfOps++;
        }

        return minNumOfOps;
    }
}