class Solution {
    public int countQuadruplets(int[] nums) {
        /*
            Time complexity = O(n^2), 
            Space complexity = O(n^2) -> Auxiliary space for the diffFreqMap.
        */
        
        int n = nums.length;
        int quadrapletsCount = 0;
        HashMap<Integer, Integer> diffFreqMap = new HashMap<>();

        for(int b = (n - 3); b > 0; b--){ // O(n)
            int c = (b + 1);

            for(int d = (c + 1); d < n; d++){ // O(n)
                int diff = (nums[d] - nums[c]);
                diffFreqMap.put(diff, diffFreqMap.getOrDefault(diff, 0) + 1);
            }

            for(int a = 0; a < b; a++){ // O(n)
                int sum = (nums[a] + nums[b]);
                quadrapletsCount += diffFreqMap.getOrDefault(sum, 0);
            }
        }

        return quadrapletsCount;
    }
}