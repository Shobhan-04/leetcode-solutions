class Solution {
    public List<String> cellsInRange(String s) {
        /*
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for lstOfCells.
        */
        
        int n = s.length();
        char startRow = s.charAt(0), startCol = s.charAt(1);
        char endRow = s.charAt(3), endCol = s.charAt(4);

        List<String> lstOfCells = new ArrayList<>();

        for(char row = startRow; row <= endRow; row++){
            for(char col = startCol; col <= endCol; col++){
                lstOfCells.add("" + row + col);
            }
        }

        return lstOfCells;
    }
}