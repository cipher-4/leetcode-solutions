class Solution:
    def twoSum(self, numbers: list[int], target: int) -> list[int]:

        res = []
        l=0
        r=len(numbers)-1

        while(l<=r):
            sum = numbers[l] + numbers[r]
            if sum == target:
                res.append(l+1)
                res.append(r+1)
                return res
            elif sum > target:
                r -= 1
            elif sum < target:
                l += 1

        return [-1,-1]
             
        