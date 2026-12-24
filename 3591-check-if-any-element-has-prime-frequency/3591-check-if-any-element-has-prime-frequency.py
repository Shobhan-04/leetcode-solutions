class Solution:
    def isPrime(self, num: int) -> bool :
        if(num <= 1) : # Base case
            return False

        for i in range(2, int(sqrt(num)) + 1) :
            if(num % i == 0) :
                return False

        return True 

    def checkPrimeFrequency(self, nums: List[int]) -> bool:
        '''
            Brute force approach :-
                Time complexity = O(n), 
                Space complexity = O(1) -> Auxiliary space for the freq_lst
        '''

        n = len(nums)
        freq_lst = [0] * 101

        for i in range(n) :
            num = nums[i]
            freq_lst[num] += 1

        for freq_of_elem in freq_lst :
            if(self.isPrime(freq_of_elem)) :
                return True
        
        return False

