class Solution:
    def toSeconds(self, time: str) -> int :
        hh, mm, ss = int(time[0 : 2]), int(time[3 : 5]), int(time[6 : 8])
        calculate_time = (hh * 3600) + (mm * 60) + ss

        return calculate_time

    def secondsBetweenTimes(self, startTime: str, endTime: str) -> int:
        '''
            Time complexity = O(1), 
            Space complexity = O(1)
        '''

        start, end = self.toSeconds(startTime), self.toSeconds(endTime)
        return(end - start) 