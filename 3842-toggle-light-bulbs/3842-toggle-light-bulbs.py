class Solution:
    def toggleLightBulbs(self, bulbs: list[int]) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        '''

        n = len(bulbs)
        state = [False] * 101
        result = []

        for i in range(n) :
            bulb = bulbs[i]
            state[bulb] = not state[bulb]
        
        for bulb in range(1, 101) :
            if(state[bulb] == True) :
                result.append(bulb)
        
        return result