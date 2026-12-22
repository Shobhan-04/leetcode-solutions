class Solution:
    def findKDistantIndices(self, nums: list[int], key: int, k: int) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the result array.
        '''

        n = len(nums)
        result = []

        for j in range(n) :
            num = nums[j]

            if(num == key) :
                start, end = max(j - k, 0), min(j + k, n - 1)
                m = len(result)

                if(result and result[-1] >= start) :
                    start = result[-1] + 1

                for i in range(start, end + 1) :
                    result.append(i)
        
        return result