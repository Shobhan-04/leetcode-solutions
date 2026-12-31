class Solution {
    public int[] getSneakyNumbers(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1) 
        */
        
        int n = nums.length;
        int[] result = new int[2];
        int idx = 0;

        for(int i = 0; i < n; i++){
            int num = nums[i];
            int val = (num % n);

            if(nums[val] >= n){
                result[idx++] += val;
                if(idx == 2) break;
            }

            nums[val] += n;
        }

        return result;
    }
}