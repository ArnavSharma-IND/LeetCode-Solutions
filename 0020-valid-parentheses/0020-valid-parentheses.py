class Solution:
    def isValid(self, s: str) -> bool:
        unclosed = []
        matches = {')': '(', '}': '{', ']': '['}
        for c in s:
            if c in "({[":
                unclosed.append(c)
            else:
                if len(unclosed) == 0:
                    return False
                expected = matches[c]
                returned = unclosed.pop()
                if returned != expected:
                    return False
        return len(unclosed) == 0