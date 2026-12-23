class Solution:
    def appealSum(self, s: str) -> int:
        '''
            Contribution of a character possible in how many substrings :-

                For (i = 1) : 'b' :- ["ab", "abc", "abcb", "b", "bc", "bcb"];
                For (i = 3) : 'b' :- ["abcb", "bcb", "cb", "b"] -> Duplicates : "abcb" and "bcb".

            Time complexity = O(n), 
            Space complexity = O(26) = O(1) 
        '''

        n = len(s)
        last_appearance_char_lst = [-1] * 26
        total_appeal = 0

        for i in range(n) :
            s_ch = s[i]

            index = ord(s_ch) - ord('a') # index at particular ASCII character.
            last_index = last_appearance_char_lst[index] # Getting the last index int the list.

            # The appeal of a string is the number of distinct characters found in the string. Total appeal of a string formula :-
            total_appeal += (i - last_index) * (n - i)

            last_appearance_char_lst[index] = i # Re-initializing the last_appearance_char_lst with i.
        
        return total_appeal # Return the total appeal of all of its substrings.