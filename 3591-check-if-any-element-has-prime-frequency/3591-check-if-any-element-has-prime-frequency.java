class Solution {
    public boolean isPrime(int num){
        if(num <= 1) return false;

        for(int i = 2; i * i <= num; i++){
            if(num % i == 0) return false;
        }

        return true;
    }

    public boolean checkPrimeFrequency(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        */
        
        int n = nums.length;
        int[] freqArr = new int[101];

        for(int i = 0; i < n; i++){
            int num = nums[i];
            freqArr[num]++;
        }

        for(int i = 0; i < 101; i++){
            int freqOfElem = freqArr[i];
            if(isPrime(freqOfElem)) return true;
        }

        return false;
    }
}