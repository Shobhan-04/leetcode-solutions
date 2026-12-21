class Solution {
    public int maxProduct(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = nums.length;
        int largest = Integer.MIN_VALUE, secondLargest = Integer.MIN_VALUE;
        int maximumProduct = 1;

        for(int i = 0; i < n; i++){ // O(n)
            int num = nums[i];
            
            if(num > largest){
                secondLargest = largest;
                largest = num;
            }else if(num > secondLargest){
                secondLargest = num;
            }
        }

        maximumProduct = (largest - 1) * (secondLargest - 1);

        return maximumProduct;
    }
}