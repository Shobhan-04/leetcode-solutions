class Solution {
    public List<Integer> sequentialDigits(int low, int high) {
        /*
            Time complexity = O(1), 
            Space complexity = O(9) + O(36) = O(1) -> At any instant queue holds at most 9 elements and sortedLst stores 36 elements.
        */
        
        Queue<Integer> queue = new ArrayDeque<>();

        for(int i = 1; i <= 9; i++){ // O(1)
            queue.offer(i);
        }

        List<Integer> sortedLst = new ArrayList<>();

        while(!queue.isEmpty()){
            int firstElem = queue.poll();

            if(firstElem > high) break;
            else if(firstElem >= low) sortedLst.add(firstElem);

            int lastDigit = (firstElem % 10);

            if(lastDigit + 1 <= 9){
                queue.offer(firstElem * 10 + (lastDigit + 1)); // firstElem = 12 --> 123.
            }
        }

        return sortedLst;
    }
}