class Solution {
    public long numberOfPairs(int[] nums1, int[] nums2, int k) {
        /*
            Time complexity = O(n + m), 
            Space complexity = O(1)
        */

        int m = nums1.length, n = nums2.length;
        long totalNumOfGoodPairs = 0;

        // Finding the maximum value present in the nums2 array :-
        int maxNums2 = Integer.MIN_VALUE;

        for(int j = 0; j < n; j++){ // O(n)
            int numJ = nums2[j];
            if(numJ > maxNums2) maxNums2 = numJ;
        }

        int[] freqNums2 = new int[maxNums2 + 1];
        Arrays.fill(freqNums2, 0);

        for(int j = 0; j < n; j++){ // O(n)
            int numJ = nums2[j];
            freqNums2[numJ]++;
        }

        for(int i = 0; i < m; i++){ // O(m)
            int numI = nums1[i];
            if(numI % k != 0) continue;

            int target = (numI / k);

            for(int d = 1; d * d <= target; d++){
                if(target % d == 0){
                    if(d <= maxNums2){
                        totalNumOfGoodPairs += freqNums2[d];
                    }

                    int other = (target / d);

                    if(other != d && other <= maxNums2){
                        totalNumOfGoodPairs += freqNums2[other];
                    }
                }
            }
        }

        return totalNumOfGoodPairs;
    }
}