class Solution {
    public int countMatches(List<List<String>> items, String ruleKey, String ruleValue) {
        /*
            Time complexity = O(n), 
            Space complexity = O(1)
        */
        
        int n = items.size();
        int matchingItemsCount = 0;
        int targetIndex = 0;

        if(ruleKey.equals("type")) targetIndex = 0;
        else if(ruleKey.equals("color")) targetIndex = 1;
        else if(ruleKey.equals("name")) targetIndex = 2;

        for(int i = 0; i < n; i++){ // O(m)
            String item = items.get(i).get(targetIndex);
            if(item.equals(ruleValue)) matchingItemsCount++;
        }

        return matchingItemsCount;
    }
}