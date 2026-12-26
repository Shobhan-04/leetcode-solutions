class Solution:
    def successfulPairs(self, spells: list[int], potions: list[int], success: int) -> list[int]:
        '''
            Binary Search approach (Optimal) :-

                Time complexity = O((n + m) log(m)), 
                Space complexity = O(n + log(m)) -> Auxiliary space for the pairs array and log(m) for sorting the potions array.
        '''

        n, m = len(spells), len(potions)

        pairs = [0] * n

        potions.sort()

        for i in range(n) :
            spells_strength = spells[i]
            left, right = 0, (m - 1)
            first_valid_index = m

            while(left <= right) :
                mid = left + (right - left) // 2
                product_pair = (spells_strength * potions[mid])

                if(product_pair >= success) :
                    first_valid_index = mid
                    right = (mid - 1)
                else :
                    left = (mid + 1)
            
            successful_pair_count = (m - first_valid_index)
            pairs[i] = successful_pair_count
    
        return pairs