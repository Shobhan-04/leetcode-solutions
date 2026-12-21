class Solution:
    def maxFrequencyElements(self, nums: List[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        '''

        n = len(nums)

        temp_list = [0] * 101

        max_freq, count_elems = 0, 0

        for i in range(n) :
            num = nums[i]
            temp_list[num] += 1
            curr_freq = temp_list[num] 

            if(curr_freq > max_freq) :
                max_freq = curr_freq
                count_elems = max_freq
            elif(curr_freq == max_freq) :
                count_elems += max_freq

        return count_elems