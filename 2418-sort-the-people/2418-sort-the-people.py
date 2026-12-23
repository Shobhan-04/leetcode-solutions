class Solution:
    def sortPeople(self, names: list[str], heights: list[int]) -> list[str]:
        '''
            Time complexity = O(n log(n)), 
            Space complexity = O(n) -> Auxiliary space for the peoleMap and the sortedNames array.
        '''
    
        m, n = len(names), len(heights)
        people_dict = dict()

        for i in range(n) :
            name, height = names[i], heights[i]
            people_dict[height] = name 

        sorted_names = []

        for height, name in sorted(people_dict.items(), reverse = True) :
            sorted_names.append(name)

        return sorted_names