class Solution {
    public int numberOfPairs(int[] nums1, int[] nums2, int k) {
        /*
            Time complexity = O(n * m), 
            Space complexity = O(1)
        */
        
        int m = nums1.length, n = nums2.length;
        int totalNoOfGoodPairs = 0;

        for(int i = 0; i < m; i++){ // O(m)
            int num_i = nums1[i];

            for(int j = 0; j < n; j++){ // O(n)
                int num_j = nums2[j];
                int divisor = (num_j * k);

                if(num_i % divisor == 0){
                    totalNoOfGoodPairs++;
                }
            }
        }

        return totalNoOfGoodPairs;
    }
}