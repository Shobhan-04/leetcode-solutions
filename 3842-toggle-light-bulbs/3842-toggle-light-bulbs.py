class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        '''
            Optimal approach :-
            
                Time complexity = O(n), 
                Space complexity = O(101) = O(1)
        '''

        n = len(bulbs)
        result = []
        state_lst = [False] * 101

        for i in range(n) :
            bulb = bulbs[i]
            state_lst[bulb] = not state_lst[bulb]
        
        for bulb in range(1, 101) :
            if(state_lst[bulb] == True) :
                result.append(bulb)
        
        return result