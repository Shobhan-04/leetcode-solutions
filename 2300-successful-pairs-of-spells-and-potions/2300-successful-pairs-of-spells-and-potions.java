class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        /*
            Binary Search approach (Optimal) :-

                Time complexity = O((n + m) log(m)), 
                Space complexity = O(n + log(m)) -> Auxiliary space for the pairs array and log(m) for sorting the potions array.
        */
        
        int n = spells.length, m = potions.length;
        
        int[] pairs = new int[n];

        Arrays.sort(potions); // Sorting the potions array before performing the Binary Search.

        for(int i = 0; i < n; i++){ // O(n)
            long spellsStrength = spells[i];
            int left = 0, right = (m - 1);
            int firstValidIndex = m;

            while(left <= right){
                int mid = left + (right - left) / 2;
                long productPair = (spellsStrength * potions[mid]);

                if(productPair >= success){
                    firstValidIndex = mid;
                    right = (mid - 1);
                }else{
                    left = (mid + 1);
                }
            }

            int successfulPairCount = (m - firstValidIndex);

            pairs[i] = successfulPairCount;
        }

        return pairs;
    }
}