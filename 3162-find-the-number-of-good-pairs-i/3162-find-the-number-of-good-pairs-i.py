class Solution:
    def numberOfPairs(self, nums1: List[int], nums2: List[int], k: int) -> int:
        '''
            Time complexity = O(n + m), 
            Space complexity = O(1)
        '''

        m, n = len(nums1), len(nums2)
        total_num_of_pairs = 0
        freq_nums2 = [0] * 51

        for j in range(n) : # O(n)
            num_j = nums2[j]
            freq_nums2[num_j] += 1

        for i in range(m) : # O(m)
            num_i = nums1[i]
            if(num_i % k != 0) :
                continue
            
            target = (num_i // k)
            for d in range(1, int(sqrt(target)) + 1) :
                if(target % d == 0) :
                    total_num_of_pairs += freq_nums2[d]
                    other = (target // d)
                
                    if(other != d and other <= 50) :
                        total_num_of_pairs += freq_nums2[other]

        return total_num_of_pairs