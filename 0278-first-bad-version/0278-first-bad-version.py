# The isBadVersion API is already defined for you.
# def isBadVersion(version: int) -> bool:

class Solution:
    def firstBadVersion(self, n: int) -> int:
        '''
            Time complexity = O(log(n)),
            Space complexity = O(1)
        '''

        low, high = 1, n
        bad_version_count = n

        while(low <= high) :
            mid = low + (high - low) // 2

            if(isBadVersion(mid)) :
                bad_version_count = mid
                high = (mid - 1)
            
            else :
                low = (mid + 1)
        
        return bad_version_count