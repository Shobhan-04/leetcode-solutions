class Solution {
    public String kthDistinct(String[] arr, int k) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for the countMap.
        */
        
        int n = arr.length;
        HashMap<String, Integer> countMap = new HashMap<>();

        int i = 0;

        while(i < n){ // O(n)
            String arrElem = arr[i];
            countMap.put(arrElem, countMap.getOrDefault(arrElem, 0) + 1);

            i++;
        }

        String kThDistinctString = "";
        int distinctCount = 0;

        i = 0;

        while(i < n){ // O(n)
            String arrElem = arr[i];

            if(countMap.get(arrElem) == 1){
                distinctCount++;

                if(distinctCount == k) return kThDistinctString = arrElem;
            }

            i++;
        }

        return kThDistinctString;
    }
}