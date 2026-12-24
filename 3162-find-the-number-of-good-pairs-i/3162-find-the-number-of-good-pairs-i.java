class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        /*
            Time complexity = O(n + m), 
            Space complexity = O(1)
        */
        
        int m = nums1.length, n = nums2.length;
        int totalNoOfGoodPairs = 0;
        int[] freqNums2 = new int[51];
        Arrays.fill(freqNums2, 0);

        for(int j = 0; j < n; j++){
            int numJ = nums2[j];
            freqNums2[numJ]++;
        }

        for(int i = 0; i < m; i++){
            int numI = nums1[i];
            if(numI % k != 0) continue;

            int target = (numI / k);

            for(int d = 1; d * d <= target; d++){
                if(target % d == 0){
                    totalNoOfGoodPairs += freqNums2[d];
                    int other = (target / d);

                    if( other != d && other <= 50){
                        totalNoOfGoodPairs += freqNums2[other];
                    }
                }
            }
        }

        return totalNoOfGoodPairs;
    }
}