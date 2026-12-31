class Solution:
    def minOperations(self, boxes: str) -> list[int]:
        '''
            Time complexity = O(n^2), 
            Space complexity = O(n) -> Auxiliary space for the resultant answer array.
        '''

        n = len(boxes)
        answer = [0] * n
        i = 0

        while(i < n) : # O(n)
            j, moves = 0, 0

            while(j < n) : # O(n)
                box = boxes[j]

                if(box == '1') :
                    moves += abs(i - j)
                
                j += 1
            
            answer[i] = moves

            i += 1
        
        return answer