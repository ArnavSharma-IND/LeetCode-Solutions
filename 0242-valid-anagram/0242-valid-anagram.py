class Solution:
    def isAnagram(self, s: str, t: str) -> bool:
        if not len(s) == len(t):
            return False

        for c in set(s):
            if not s.count(c) == t.count(c):
                return False
        return True