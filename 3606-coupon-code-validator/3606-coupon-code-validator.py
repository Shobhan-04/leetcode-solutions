class Solution:
    def isValidCode(self, code : str) -> bool :
        n = len(code)

        if(not code) :
            return False

        for i in range(n) :
            code_ch = code[i]

            if(code_ch != '_' and not code_ch.isalnum()) :
                return False
        
        return True

    def validateCoupons(self, code: List[str], businessLine: List[str], isActive: List[bool]) -> List[str]:
        '''
            - Time complexity = O(n log(n) + n * L), where L is the maximum length of a copuson string.
            
            - Space complexity = O(n) -> Auxiliary space for the valid_coupons_lst and business_area.
        '''

        m, n = len(code), len(businessLine)

        valid_coupons_lst = []
        
        business_area = ["electronics", "grocery", "pharmacy", "restaurant"]
        order = {b : i for i, b in enumerate(business_area)}

        indices = list(range(len(code)))
        indices.sort(key = lambda i : (order.get(businessLine[i] , len(business_area)), code[i]))

        for idx in indices :
            particular_code = code[idx]
            business_domain = businessLine[idx]

            if(isActive[idx] == True and self.isValidCode(particular_code) and business_domain in business_area) :
                valid_coupons_lst.append(particular_code)
        
        return valid_coupons_lst