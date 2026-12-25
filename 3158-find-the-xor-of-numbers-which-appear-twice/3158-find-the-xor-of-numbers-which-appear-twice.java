class Solution {
    public int duplicateNumbersXOR(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the freqSet.
        */
        
        int n = nums.length;
        int xorOfNums = 0;
        HashSet<Integer> freqSet = new HashSet<>();

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];

            if(freqSet.contains(num)){
                xorOfNums ^= num;
            }else{
                freqSet.add(num);
            }
        }

        return xorOfNums;
    }
}