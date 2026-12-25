class Solution:
    def minDistinctFreqPair(self, nums: list[int]) -> list[int]:
        '''
            Time complexity = O(n log(n)), 
            Space complexity = O(n) -> Auxiliary space for the freqMap.
        '''

        n = len(nums)
        freq_dict = defaultdict(int)

        for i in range(n) :
            num = nums[i]
            freq_dict[num] = freq_dict.get(num, 0) + 1

        sorted_keys = sorted(freq_dict.keys())
        x = sorted_keys[0]
        freq_x = freq_dict[x]
        result = [-1] * 2
        
        for key in sorted_keys :
            value = freq_dict[key]

            if(key > x and value != freq_x) :
                result[0] = x
                result[1] = key
                break

        return result 