class Solution:
    def countSpecialIntegers(self, nums: list[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for index_dict.
        '''

        n = len(nums)
        index_dict = defaultdict(list)

        for i in range(n) :
            num = nums[i]
            index_dict[num].append(i)
        
        equally_spaced_occurences_count = 0
        
        for key, indexes in index_dict.items() :
            if(len(indexes) == 3) :
                if(indexes[1] - indexes[0] == indexes[2] - indexes[1]) :
                    equally_spaced_occurences_count += 1
        
        return equally_spaced_occurences_count