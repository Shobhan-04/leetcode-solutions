class Solution:
    def sequentialDigits(self, low: int, high: int) -> list[int]:
        '''
            Time complexity = O(1), 
            Space complexity = O(9) + O(36) = O(1) -> At any instant queue holds at most 9 elements and sortedLst stores 36 elements.
        '''

        queue, sorted_lst = deque(range(1, 10)), []

        while(len(queue) != 0) :
            first_elem = queue.popleft()
            
            if(first_elem > high) :
                break
            elif(first_elem >= low) :
                sorted_lst.append(first_elem)

            last_digit = (first_elem % 10)

            if((last_digit + 1) <= 9) :
                queue.append((first_elem * 10) + (last_digit + 1))
        
        return sorted_lst