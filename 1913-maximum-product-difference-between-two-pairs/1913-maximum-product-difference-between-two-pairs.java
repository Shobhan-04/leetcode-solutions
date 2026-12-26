class Solution {
    public int maxProductDifference(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1) 
        */
        
        int n = nums.length;
        int maxProdDiff = Integer.MIN_VALUE;
        int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
        int smallest = Integer.MAX_VALUE, secondSmallest = Integer.MAX_VALUE;

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];

            if(num > largest){
                secondLargest = largest;
                largest = num;
            }else if(num > secondLargest){
                secondLargest = num;
            }
            
            if(num < smallest){
                secondSmallest = smallest;
                smallest = num;
            }else if(num < secondSmallest){
                secondSmallest = num;
            }
        }

        maxProdDiff = (largest * secondLargest) - (smallest * secondSmallest);

        return maxProdDiff;
    }
}