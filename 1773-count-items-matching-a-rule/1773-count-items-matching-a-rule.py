class Solution:
    def countMatches(self, items: list[list[str]], ruleKey: str, ruleValue: str) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(1)
        '''

        n = len(items)
        target_index = 0

        if(ruleKey == "type") : 
            target_index = 0
        elif(ruleKey == "color") : 
            target_index = 1
        elif(ruleKey == "name") :
            target_index = 2

        i = 0

        matching_items_count = 0

        while(i < n) : # O(n)
            item = items[i][target_index]
            
            if(item == ruleValue) :
                matching_items_count += 1

            i += 1

        return matching_items_count