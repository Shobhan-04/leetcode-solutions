class Solution:
    def maximumUnits(self, boxTypes: list[list[int]], truckSize: int) -> int:
        '''
            Time complexity = O(n log(n)) + O(n)  = O(n log(n)), 
            Space complexity = O(log(n)) -> Auxiliary space used for sorting. 
        '''

        # Sorting the array in reverse order :-
        boxTypes.sort(key = lambda x : x[1], reverse = True)
        max_total_units = 0

        for boxType in boxTypes :
            number_of_boxes = boxType[0]
            number_of_units_per_box = boxType[1]

            boxes_to_take = min(truckSize, number_of_boxes)

            max_total_units += (number_of_units_per_box * boxes_to_take)
            truckSize -= boxes_to_take

            if(truckSize == 0) :
                break
            
        return max_total_units