class Solution {
    public int maxFrequencyElements(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        */
        
        int n = nums.length;
        
        int[] tempArr = new int[101];
        Arrays.fill(tempArr, 0);

        int maxFreq = 0, countElems = 0;

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];
            tempArr[num]++;

            int currFreq = tempArr[num];

            if(currFreq > maxFreq){
                maxFreq = currFreq;
                countElems = maxFreq;
            }else if(currFreq == maxFreq){
                countElems += maxFreq;
            }
        }

        return countElems;
    }
}