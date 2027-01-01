/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        /*
            Time complexity = O(log(n)),
            Space complexity = O(1) 
        */
        
        int badVersionCount = n;
        int low = 1, high = n; 

        while(low <= high){
            int mid = low + (high - low) / 2;

            if(isBadVersion(mid)){
                badVersionCount = mid;
                high = (mid - 1);
            }

            else low = (mid + 1); 
        }

        return badVersionCount;
    }
}