class Solution:
    def secondHighest(self, s: str) -> int:
        '''
            Optimal approach :-

                Time complexity = O(n), 
                Space complexity = O(1)
        '''

        n = len(s)
        second_largest, largest = -1, -1

        for i in range(n) :
            s_ch = s[i]

            if(not s_ch.isdigit()) :
                continue
        
            num = int(s_ch)

            if(num > largest) :
                second_largest = largest
                largest = num
            
            elif(num < largest and num > second_largest) :
                second_largest = num
        
        return second_largest