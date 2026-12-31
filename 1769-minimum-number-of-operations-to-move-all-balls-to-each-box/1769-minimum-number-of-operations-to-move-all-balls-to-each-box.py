class Solution:
    def minOperations(self, boxes: str) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the resultant answer array.
        '''

        n = len(boxes)
        answer = [0] * n
        moves, balls = 0, 0

        i = 0

        while(i < n) : # O(n)
            box = boxes[i]
            answer[i] += moves

            if(box == '1') :
                balls += 1                        
            
            moves += balls

            i += 1
        
        j = (n - 1)
        moves, balls = 0, 0
        
        while(j >= 0) : # O(n)
            box = boxes[j]
            answer[j] += moves

            if(box == '1') :
                balls += 1
            
            moves += balls

            j-= 1

        return answer