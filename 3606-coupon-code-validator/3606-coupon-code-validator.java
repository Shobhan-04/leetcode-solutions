class Solution {
    public boolean isValidCode(String s){
        int n = s.length();
        
        if(s == null || n == 0) return false;

        for(int i = 0; i < n; i++){
            char sCh = s.charAt(i);

            if(sCh != '_' && !Character.isLetterOrDigit(sCh)) return false;
        }

        return true;
    }

    public List<String> validateCoupons(String[] code, String[] businessLine, boolean[] isActive) {
        /*
            - Time complexity = O(n log(n) + n * L), where L is the maximum length of a copuson string.
            
            - Space complexity = O(n) -> Auxiliary space for the validCouponsLst and businessArea.
        */
        
        int m = code.length, n = businessLine.length;

        List<String> validCouponsLst = new ArrayList<>();
        List<String> businessArea = Arrays.asList("electronics", "grocery", "pharmacy", "restaurant");

        Integer[] indices = new Integer[m];

        for(int i = 0; i < m; i++){
            indices[i] = i;
        }

        Arrays.sort(indices, (a, b) -> { // O(n log(n))
            int compare = Integer.compare(businessArea.indexOf(businessLine[a]), businessArea.indexOf(businessLine[b]));
            return(compare != 0 ? compare : code[a].compareTo(code[b])); 
        });

        for(int index : indices){
            String particularCode = code[index];
            String businessDomain = businessLine[index];

            if(isActive[index] == true && isValidCode(particularCode) && businessArea.contains(businessDomain))
            {
                validCouponsLst.add(particularCode);
            }
        }

        return validCouponsLst;
    }
}