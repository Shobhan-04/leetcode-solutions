class Solution:
    def isSubstringPresent(self, s: str) -> bool:
        '''
            Time complexity = O(n), 
            Space complexity = O(1) -> seen_set stores (26 * 26) = 676 letters.
        '''

        n = len(s)

        seen_set = set()

        for i in range(n - 1) :
            s_ch, s_next_ch = s[i], s[i + 1]
            sub_str = "" + s_ch + s_next_ch
            rev_str = "" + s_next_ch + s_ch

            seen_set.add(sub_str)

            if(rev_str in seen_set) :
                return True
        
        return False