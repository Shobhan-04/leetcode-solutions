class Solution:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], k: int) -> int:
        '''
            Time complexity = O(n + m), 
            Space complexity = O(1)
        '''

        m, n = len(nums1), len(nums2)
        total_num_of_pairs = 0

        for i in range(m) :
            num_i = nums1[i]

            for j in range(n) :
                num_j = nums2[j]
                divisor = (num_j * k)

                if(num_i % divisor == 0) :
                    total_num_of_pairs += 1
        
        return total_num_of_pairs