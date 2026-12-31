class Solution:
    def kthDistinct(self, arr: list[str], k: int) -> str:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the count_dict.
        '''

        n = len(arr)
        count_dict = Counter(arr)

        distinct_count = 0
        k_th_distinct_string = ""

        i = 0

        while(i < n) : # O(n)
            str_elem = arr[i]

            if(count_dict[str_elem] == 1) :
                distinct_count += 1

                if(distinct_count == k) :
                    k_th_distinct_string = arr[i]

            i += 1 

        return k_th_distinct_string