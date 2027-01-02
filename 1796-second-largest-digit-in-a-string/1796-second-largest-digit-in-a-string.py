class Solution:
    def secondHighest(self, s: str) -> int:
        '''
            Better approach :-

                Time complexity = O(n), 
                Space complexity = O(1)
        '''

        n = len(s)
        num_set = set()

        for i in range(n) :
            s_ch = s[i]

            if(s_ch.isdigit()) :
                num_set.add(s_ch)
            
        second_largest, largest = -1, -1
        
        for num_ch in num_set :
            num = int(num_ch)

            if(num > largest) :
                second_largest = largest
                largest = num
            
            elif(num > second_largest) :
                second_largest = num
        
        return second_largest