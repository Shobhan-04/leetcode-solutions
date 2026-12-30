class Solution:
    def minLights(self, lights: list[int]) -> int:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -. Auxiliary space for the diff array.
        '''

        n = len(lights)

        i = 0
        diff = [0] * n

        while(i < n) : # O(n)
            light = lights[i]

            if(light > 0) :
                start, end = max(0, i - light), min(n - 1, i + light)
                diff[start] += 1

                if((end + 1) < n) :
                    diff[(end + 1)] -= 1

            i += 1
        
        i = 0
        cumulative_sum, bulb_count = 0, 0

        while(i < n) : # O(n)
            cumulative_sum += diff[i]

            if(cumulative_sum == 0) :
                cumulative_sum += 1
                bulb_count += 1

                end = min((n - 1), (i + 2))

                if((end + 1) < n) :
                    diff[(end + 1)] -= 1

            i += 1
        
        return bulb_count
