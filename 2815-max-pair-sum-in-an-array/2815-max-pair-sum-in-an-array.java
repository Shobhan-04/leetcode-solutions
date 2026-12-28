class Solution {
    public int getLargestDigitNum(int num){
        int maxDigit = 0;

        while(num > 0){
            int rem = (num % 10);
            maxDigit = Math.max(maxDigit, rem);
            
            if(maxDigit == 9) return 9;
            num /= 10;
        }

        return maxDigit;
    }

    public int maxSum(int[] nums) {
        /*
            Better approach :-
            
                Time complexity = O(n^2), 
                Space complexity = O(1)
        */
        
        int n = nums.length;
        int maxDigitNumI = -1, maxDigitNumJ = -1;
        int maxSum = -1;

        for(int i = 0; i < n; i++){ // O(n^2)
            int numI = nums[i];
            maxDigitNumI = getLargestDigitNum(numI);

            for(int j = (i + 1); j < n; j++){ // O(n^2)
                int numJ = nums[j];
                maxDigitNumJ = getLargestDigitNum(numJ);

                if(maxDigitNumI == maxDigitNumJ){
                    maxSum = Math.max(maxSum, numI + numJ);
                }
            }
        }

        return maxSum;
    }
}