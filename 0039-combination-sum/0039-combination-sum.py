class Solution:
    def combinationSum(self, candidates: list[int], target: int) -> list[list[int]]:
        # for each int, we can select, or skip
        # so we can do something like backtracking
        # we want to guarantee that once we skip, we no longer consider this candidate
        res = []
        cur = []
        candidates.sort()
        def select(i, curSum):
            if curSum == target:
                res.append(cur.copy())
                return
            for j in range(i, len(candidates)):
                if curSum + candidates[j] > target:
                    return
                cur.append(candidates[j])
                select(j, curSum + candidates[j])
                cur.pop()
        select(0, 0)
        return res