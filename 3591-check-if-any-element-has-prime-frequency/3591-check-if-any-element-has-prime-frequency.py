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
                Space complexity = O(n) -> Auxiliary space for the freq_dict
        '''

        n = len(nums)
        freq_dict = Counter(nums)

        for elem, freq_of_elem in freq_dict.items() :
            if(self.isPrime(freq_of_elem)) :
                return True
        
        return False

