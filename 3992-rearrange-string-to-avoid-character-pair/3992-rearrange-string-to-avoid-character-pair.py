class Solution:
    def rearrangeString(self, s: str, x: str, y: str) -> str:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the middle_chars and result.
        '''

        n = len(s)
        middle_chars = []
        count_x, count_y = 0, 0

        for i in range(n) :
            s_ch = s[i]

            if s_ch == x :
                count_x += 1
            elif(s_ch == y) :
                count_y += 1
            else :
                middle_chars.append(s_ch)

        result = []
        
        for i in range(count_y) :
            result.append(y)

        result.extend(middle_chars)

        for i in range(count_x) :
            result.append(x)
        
        return "".join(result)