class Solution:
    def countEqualAdjacentPairs(self, s : str) -> int :
        n = len(s)
        count_pairs = 0

        for i in range(n - 1) :
            s_ch, s_next_ch = s[i], s[i + 1]

            if(s_ch == s_next_ch) :
                count_pairs += 1

        return count_pairs 

    def getFilteredRotations(self, s : str, k : int) -> list[str] :
        n = len(s)
        equal_adjacent_strs_lst = []

        for i in range(n):
            rotated_string = s[i : ] + s[ : i]
            score = self.countEqualAdjacentPairs(rotated_string)

            if(score == k) :
                equal_adjacent_strs_lst.append(rotated_string)
        
        return equal_adjacent_strs_lst

    def countRotations(self, s: str, k: int) -> int:
        '''
            Time complexity = O(n^2), 
            Space complexity = O(n^2) -> Auxiliary space for the equalAdjacentStrsList where there is n strings and O(n) strings per character => O(n * n) = O(n^2).
        '''

        equal_adjacent_strs_lst = self.getFilteredRotations(s, k)
        rotations_count = len(equal_adjacent_strs_lst)
        
        return rotations_count