class Solution {
    public int minOperations(List<Integer> nums, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the opsSet.
        */
        
        int n = nums.size();
        HashSet<Integer> opsSet = new HashSet<>();

        int minNoOfOps = 0;

        int i = (n - 1);

        while(i >= 0){
            int num = nums.get(i);

            if(opsSet.size() == k) break;            
            else if(num <= k) opsSet.add(num);
            minNoOfOps++;

            i--;
        }

        return minNoOfOps;
    }
}