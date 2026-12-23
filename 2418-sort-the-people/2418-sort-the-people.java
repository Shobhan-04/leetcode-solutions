class Solution {
    public String[] sortPeople(String[] names, int[] heights) {
        /*
            Time complexity = O(n log(n)), 
            Space complexity = O(n) -> Auxiliary space for the peoleMap and the sortedNames array.
        */
        
        int m = heights.length, n = names.length;
        // Sort the people map in ascending order of their height :-
        TreeMap<Integer, String> peopleMap = new TreeMap<>(Collections.reverseOrder());

        for(int i = 0; i < n; i++){ // O(n)
            int height = heights[i];
            String name = names[i];
            peopleMap.put(height, name);
        }

        String[] sortedNames = new String[n];
        int idx = 0;

        for(Map.Entry<Integer, String> entry : peopleMap.entrySet()){
            int height = entry.getKey();
            String name = entry.getValue();
            sortedNames[idx++] = name;
        }

        return sortedNames;
    }
}