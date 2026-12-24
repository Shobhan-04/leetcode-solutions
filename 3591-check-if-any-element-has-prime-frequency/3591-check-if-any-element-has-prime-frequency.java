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
            Space complexity = O(n) -> Auxiliary space for the freqMap.
        */
        
        int n = nums.length;
        HashMap<Integer, Integer> freqMap = new HashMap<>();

        for(int i = 0; i < n; i++){
            int num = nums[i];
            freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : freqMap.entrySet()){
            int elem = entry.getKey(), freqOfElem = entry.getValue();

            if(isPrime(freqOfElem)) return true;
        }

        return false;
    }
}