class Solution {
    public int maxFrequencyElements(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        */
        
        int n = nums.length;
        
        int[] tempArr = new int[101];
        Arrays.fill(tempArr, 0);

        int maxFreq = Integer.MIN_VALUE;

        for(int i = 0; i < n; i++){
            int num = nums[i];
            tempArr[num]++;
            maxFreq = Math.max(maxFreq, tempArr[num]);
        }

        int countElems = 0;

        for(int i = 0; i < 101; i++){
            if(tempArr[i] == maxFreq){
                countElems += maxFreq; 
            }
        }

        return countElems;
    }
}