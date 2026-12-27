class Solution:
    def countRotations(self, s: str, k: int) -> int:
        '''
            Optimized approach :-

                Time complexity = O(n), 
                Space complexity = O(n) -> Auxiliary space for the valid_rotation_indices.
        '''
        
        n = len(s)
        current_score = 0

        for i in range(n - 1) :
            s_ch, s_next_ch = s[i], s[i + 1]

            if(s_ch == s_next_ch) :
                current_score += 1

        valid_rotation_indices = []

        for i in range(n) :
            if(current_score == k) :
                valid_rotation_indices.append(i)
            
            if(s[i] == s[(i + 1) % n]) :
                current_score -= 1
            if(s[(i + n - 1) % n] == s[i]) :
                current_score += 1

        rotations_count = len(valid_rotation_indices)
        
        return rotations_count