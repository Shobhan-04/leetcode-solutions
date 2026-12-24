class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        /*
            Time complexity = O(n), 
            Space complexity = O(101) = O(1)
        */
        
        int n = bulbs.size();
        List<Integer> result = new ArrayList<>();
        boolean[] state = new boolean[101];

        for(int i = 0; i < n; i++){ // O(n) 
            int bulb = bulbs.get(i);
            state[bulb] = !state[bulb]; // Toggle every bulb regardless whether it is on or off.
        }

        for(int bulb = 1; bulb <= 100; bulb++){ // O(101) = O(1)
            if(state[bulb] == true) result.add(bulb);
        }

        return result;
    }
}