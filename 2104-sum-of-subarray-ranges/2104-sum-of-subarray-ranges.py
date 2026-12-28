class Solution:
    def subArrayRanges(self, nums: list[int]) -> int:
        '''
            Brute Force Approach :-
                Time complexity = O(n^2), 
                Space complexity = O(1)
        '''

        n = len(nums)
        sum_of_all_ranges, range = 0, 0

        i = 0

        while(i < n) :
            num_i = nums[i]
            largest, smallest = num_i, num_i
            j = i

            while(j < n) :
                num_j = nums[j]

                if(num_j > largest) :
                    largest = num_j
                elif(num_j < smallest) :
                    smallest = num_j
                
                range = (largest - smallest)
                sum_of_all_ranges += range 

                j += 1

            i += 1
        
        return sum_of_all_ranges