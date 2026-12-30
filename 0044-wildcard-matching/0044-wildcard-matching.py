class Solution:
    def isMatch(self, s:str, p:ptr) -> bool:
        star_idx = match_idx = -1
        s_idx = p_idx = 0

        while s_idx < len(s):
            if p_idx < len(p) and (s[s_idx] == p[p_idx] or p[p_idx] == '?'):
                s_idx += 1
                p_idx += 1
            
            elif p_idx < len(p) and p[p_idx] == '*':
                star_idx = p_idx
                match_idx = s_idx
                p_idx += 1

            elif star_idx != -1:
                s_idx = match_idx + 1
                match_idx = s_idx
                p_idx = star_idx + 1

            else:
                return False

        while p_idx < len(p) and p[p_idx] == '*':
            p_idx += 1

        return p_idx == len(p)




    def isMatch_recursive_backtracking(self, s:str, p:ptr) -> bool:
        new_p = ""
        prev_c = None
        for c in p:
            if c == prev_c == '*':
                continue
            prev_c = c
            new_p += c

        return self._isMatch(s, new_p)

         
    def _isMatch(self, s: str, p: str) -> bool:
        if not len(s) and not len(p):
            return True

        if len(s) and not len(p):
            return False

        s_i = p_i = 0

           
        while s_i < len(s) and p_i < len(p):
            if p[p_i] == '*':
                """
                s_z = len(s)
                while s_z >= s_i:
                    if self.isMatch(s[s_z:], p[p_i+1:]):
                        return True
                    s_z -= 1
                """
                while s_i <= len(s):
                    if self._isMatch(s[s_i:], p[p_i+1:]):
                        return True
                    s_i += 1
                return False
            elif p[p_i] == '?':
                p_i += 1
                s_i += 1
            else:
                if s[s_i] != p[p_i]:
                    return False
                p_i += 1
                s_i += 1

        if s_i == len(s):
            while p_i < len(p) and p[p_i] == '*':
                p_i += 1

        if s_i == len(s) and p_i == len(p):
            return True

        return False