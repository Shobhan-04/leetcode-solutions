class Solution:
    def maxKDistinct(self, nums: List[int], k: int) -> List[int]:
        '''
            Time complexity = O(n log(n)), 
            Space complexity = O(n) -> Auxiliary space for the unique_set and result list.
        '''

        n = len(nums)
        unique_set = set()

        for i in range(n) :
            num = nums[i]
            unique_set.add(num)

        sorted_unique = sorted(unique_set, reverse = True)

        size = min(k, len(unique_set))
        result = [0] * size
        idx = 0
        
        for unique_num in sorted_unique : 
            if(idx == size) :
                break

            result[idx] = unique_num
            idx += 1
        
        return result