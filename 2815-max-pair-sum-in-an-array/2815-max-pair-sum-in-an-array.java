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
            Optimal approach :-
            
                Time complexity = O(n), 
                Space complexity = O(1)
        */
        
        int n = nums.length;
        int maxDigit = -1;
        int maxSum = -1;
        int[] maxByDigit = new int[10];
        Arrays.fill(maxByDigit, 0); 

        for(int i = 0; i < n; i++){ // O(n^2)
            int num = nums[i];
            maxDigit = getLargestDigitNum(num);

            if(maxByDigit[maxDigit] > 0){
                maxSum = Math.max(maxSum, maxByDigit[maxDigit] + num);
            }

            maxByDigit[maxDigit] = Math.max(maxByDigit[maxDigit], num);
        }

        return maxSum;
    }
}