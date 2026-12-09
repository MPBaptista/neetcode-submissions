class Solution:
    def twoSum(self, nums: List[int], target: int) -> List[int]:
        listSize = len(nums)
        for i in range(listSize):
            for j in range(listSize):
                if nums[i] + nums[j] == target and i != j:
                    return [i, j]
        