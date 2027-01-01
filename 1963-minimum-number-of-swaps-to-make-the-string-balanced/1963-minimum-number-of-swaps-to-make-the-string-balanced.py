class Solution:
    def minSwaps(self, s: str) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the stack.
        '''

        n = len(s)
        stack = []
        min_num_of_swaps = 0

        for i in range(n) : # O(n)
            s_ch = s[i]

            if(s_ch == '[') :
                stack.append(s_ch)
            elif(len(stack) != 0) :
                stack.pop()

        m = len(stack)
        min_num_of_swaps = (m + 1) // 2

        return min_num_of_swaps