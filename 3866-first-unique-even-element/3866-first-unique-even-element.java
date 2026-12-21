class Solution {
    public int firstUniqueEven(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1) -> Auxiliary space for the uniqueEvenArr.
        */
        
        int n = nums.length;
        int[] uniqueEvenArr = new int[101]; 

        for(int i = 0; i < n; i++){
            int num = nums[i];

            if(num % 2 == 0){
                uniqueEvenArr[num]++;
            }
        }

        for(int i = 0; i < n; i++){
            int num = nums[i];

            // Checking whether the num, is divisible by 2 and has frequency as 1 in the uniqueEvenMap :-
            if(num % 2 == 0 && uniqueEvenArr[num] == 1){
                return num;
            }
        }

        return -1;
    }
}