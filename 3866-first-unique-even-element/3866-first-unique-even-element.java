class Solution {
    public int firstUniqueEven(int[] nums) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the uniqueEvenMap.
        */
        
        int n = nums.length;
        HashMap<Integer, Integer> uniqueEvenMap = new HashMap<>(); 

        for(int i = 0; i < n; i++){
            int num = nums[i];

            if(num % 2 == 0){
                uniqueEvenMap.put(num, uniqueEvenMap.getOrDefault(num, 0) + 1);
            }
        }

        for(int i = 0; i < n; i++){
            int num = nums[i];

            // Checking whether the num, is divisible by 2 and has frequency as 1 in the uniqueEvenMap :-
            if(num % 2 == 0 && uniqueEvenMap.get(num) == 1){
                return num;
            }
        }

        return -1;
    }
}