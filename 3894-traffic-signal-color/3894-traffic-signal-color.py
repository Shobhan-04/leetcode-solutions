class Solution:
    def trafficSignal(self, timer: int) -> str:
        '''
            Time complexity = O(1), 
            Space complexity = O(1)
        '''

        signal = ""

        if(timer == 0) :
            signal = "Green"
        elif(timer == 30) :
            signal = "Orange"
        elif(30 < timer <= 90) :
            signal = "Red"
        else :
            return "Invalid"
        
        return signal