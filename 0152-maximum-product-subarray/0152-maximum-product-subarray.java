class Solution {
    public int maxProduct(int[] nums) {
        /*
            Optimal Two-pointer approach :-
                Time complexity = O(n), 
                Space complexity = O(1)
        */
        
        int n = nums.length;
        int maxProductOfSubarray = Integer.MIN_VALUE;

        int i = 0;
        int prefix = 1, suffix = 1;

        while(i < n){
            int num = nums[i];

            if(prefix == 0) prefix = 1;
            else if(suffix == 0) suffix = 1;

            prefix *= num;
            suffix *= nums[n - i - 1];
            
            int currMaxProduct = Math.max(prefix, suffix);
            maxProductOfSubarray = Math.max(maxProductOfSubarray, currMaxProduct);

            i++;
        }

        return maxProductOfSubarray;
    }
}