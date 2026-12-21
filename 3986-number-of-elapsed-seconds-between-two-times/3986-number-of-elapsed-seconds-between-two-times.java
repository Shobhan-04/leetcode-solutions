class Solution {
    public int toSeconds(String time){
        int hh = Integer.parseInt(time.substring(0, 2));
        int mm = Integer.parseInt(time.substring(3, 5));
        int ss = Integer.parseInt(time.substring(6, 8));

        int calculateTime = (hh * 3600 + mm * 60 + ss);

        return(calculateTime);
    }

    public int secondsBetweenTimes(String startTime, String endTime) {
        /*
            Time complexity = O(1), 
            Space complexity = O(1)
        */
        
        int start = toSeconds(startTime);
        int end = toSeconds(endTime);

        return(end - start);
    }
}