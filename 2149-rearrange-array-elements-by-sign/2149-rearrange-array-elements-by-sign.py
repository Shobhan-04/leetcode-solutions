class Solution:
    def rearrangeArray(self, nums: list[int]) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> Auxiliary space for pos_lst, neg_lst, result.
        '''

        n = len(nums)
        pos_lst, neg_lst = [], []

        for i in range(n) :
            num = nums[i]

            if(num >= 0) :
                pos_lst.append(num)
            elif(num < 0) :
                neg_lst.append(num)
        
        result = [0] * n
        res_idx, pos_idx, neg_idx = 0, 0, 0

        while(pos_idx < len(pos_lst) and neg_idx < len(neg_lst)) :
            result[res_idx] = pos_lst[pos_idx]
            res_idx += 1
            pos_idx += 1

            result[res_idx] = neg_lst[neg_idx]
            res_idx += 1
            neg_idx += 1
        
        while(pos_idx < len(pos_lst)) :
            result[res_idx] = pos_lst[pos_idx]
            res_idx += 1
            pos_idx += 1
        
        while(neg_idx < len(neg_lst)) :
            result[res_idx] = neg_lst[neg_idx]
            res_idx += 1
            neg_idx += 1
        
        return result