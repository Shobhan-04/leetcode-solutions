class Solution:
    def getSneakyNumbers(self, nums: List[int]) -> List[int]:
        '''
            Optimized approach :-

                Time complexity = O(n), 
                Space complexity = O(1) 
        '''

        n = len(nums)

        result = [0] * 2
        idx = 0  

        for i in range(n) : # O(n)
            num = nums[i]
            val = (num % n)

            if(nums[val] >= n) :
                result[idx] += val
                
                if(idx == 2) :
                    break

                idx += 1

            else :
                nums[val] += n
        
        return result