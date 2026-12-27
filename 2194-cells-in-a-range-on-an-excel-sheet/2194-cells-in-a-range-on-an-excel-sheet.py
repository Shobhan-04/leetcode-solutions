class Solution:
    def cellsInRange(self, s: str) -> list[str]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for lst_of_cells.
        '''

        start_row, end_row = s[0], s[3]
        start_col, end_col = s[1], s[4]

        lst_of_cells = []

        for row in range(ord(start_row), ord(end_row) + 1) :
            for col in range(ord(start_col), ord(end_col) + 1) :
                lst_of_cells.append(chr(row) + chr(col))
        
        return lst_of_cells