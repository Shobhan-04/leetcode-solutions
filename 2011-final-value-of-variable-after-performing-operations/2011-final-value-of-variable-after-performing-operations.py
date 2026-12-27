class Solution:
    def finalValueAfterOperations(self, operations: list[str]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(operations)
        X = 0
        final_value_of_X = 0

        for i in range(n) : # O(n)
            operation = operations[i]

            if(operation == ("X++") or operation == ("++X")) :
                X += 1
            elif(operation == ("X--") or operation == ("--X")) :
                X -= 1

        final_value_of_X = X

        return final_value_of_X