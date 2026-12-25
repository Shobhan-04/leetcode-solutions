class Solution {
    public int countQuadruplets(int[] nums) {
        /*
            Time complexity = O(n^3), 
            Space complexity = O(101) = O(1) -> Auxiliary space for the freqArr.
        */
        
        int n = nums.length;
        int quadrapletsCount = 0;
        int[] freqArr = new int[101];

        for(int c = (n - 2); c >= 2; c--){
            freqArr[nums[c + 1]]++;

            for(int b = (c - 1); b >= 1; b--){
                int m = freqArr.length;

                for(int a = 0; a < b; a++){ // O(n)
                    int sum = (nums[a] + nums[b] + nums[c]);
                    if(sum >= 0 && sum < m) quadrapletsCount += freqArr[sum];
                }
            }
        }

        return quadrapletsCount;
    }
}