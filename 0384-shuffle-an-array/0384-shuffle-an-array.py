class Solution:
    n = 0
    original_nums = [0] * n

    def __init__(self, nums: list[int]):
        self.original_nums = nums
        self.n = len(self.original_nums)

    def reset(self) -> list[int]:
        return self.original_nums.copy()

    def shuffle(self) -> list[int]:
        '''
            Time complexity = O(n), 
            Space complexity = O(n) -> For the originalNums array.
        '''

        shuffle_nums = self.original_nums.copy()
        left_size = self.n

        for i in range(self.n - 1, -1, -1) :
            j = random.randrange(left_size)

            shuffle_nums[i], shuffle_nums[j] = shuffle_nums[j], shuffle_nums[i]
            left_size -= 1
        
        return shuffle_nums

# Your Solution object will be instantiated and called as such:
# obj = Solution(nums)
# param_1 = obj.reset()
# param_2 = obj.shuffle()