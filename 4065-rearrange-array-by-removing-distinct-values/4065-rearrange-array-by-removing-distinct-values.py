class Solution:
    def rearrangeArray(self, nums: list[int]) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the result array and count_dict.
        '''

        nums.sort()
        n = len(nums)
        count_dict = defaultdict(list)
        freq = 0

        for i in range(n) :
            num = nums[i]

            if(i > 0 and num == nums[i - 1]) :
                freq += 1
            else :
                freq = 1
            
            count_dict[freq].append(num)
        
        result = []

        for key, num_list in count_dict.items() :
            for num in num_list :
                result.append(num)
        
        return result