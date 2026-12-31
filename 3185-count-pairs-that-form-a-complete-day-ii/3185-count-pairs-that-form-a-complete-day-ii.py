class Solution:
    def countCompleteDayPairs(self, hours: List[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for complete_day_dict.
        '''

        n = len(hours)
        complete_day_pairs_count = 0
        complete_day_dict = dict()

        for i in range(n) : # O(n)
            hour = hours[i]
            complete_day = (hour % 24)
            needed = (24 - complete_day) % 24

            complete_day_pairs_count += complete_day_dict.get(needed, 0)
            complete_day_dict[complete_day] = complete_day_dict.get(complete_day, 0) + 1
        
        return complete_day_pairs_count