class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int range = 0, start = 0, end = 0;
        int[] diff = new int[n];

        for(int i = 0; i < n; i++){
            int light = lights[i];

            if(light > 0){
                start = Math.max(0, i - light);
                end = Math.min(n - 1, i + light);

                diff[start]++;

                if(end + 1 < n){
                    diff[end + 1]--;
                }
            }
        }

        int cumSum = 0, bulbCount = 0;

        for(int i = 0; i < n; i++){ // Pass - 2 :  For calculating the cumulative sum.
            cumSum += diff[i];

            if(cumSum == 0){
                bulbCount++;
                cumSum++;

                end = Math.min(n - 1, (i + 2));

                if(end + 1 < n){
                    diff[end + 1]--;
                }
            }
        }

        return bulbCount;
    }
}