class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        /*
            Optimal approach :-
            
                Time complexity = O(n), 
                Space complexity = O(101) = O(1)
        */

        int n = bulbs.size();
        List<Integer> sortedBulbsLst = new ArrayList<>();
        boolean[] stateArr = new boolean[101];
        Arrays.fill(stateArr, false);

        int i = 0;

        while(i < n){
            int bulb = bulbs.get(i);
            stateArr[bulb] = !stateArr[bulb];

            i++;
        }

        int bulb = 1;

        while(bulb < 101){
            if(stateArr[bulb] == true){
                sortedBulbsLst.add(bulb);
            }

            bulb++;
        }

        return sortedBulbsLst;
    }
}