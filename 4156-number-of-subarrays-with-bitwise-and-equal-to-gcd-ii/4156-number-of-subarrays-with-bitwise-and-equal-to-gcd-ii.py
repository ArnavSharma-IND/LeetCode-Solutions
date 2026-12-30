class Solution:
    def countSubarrays(self, A, queries):
        N = len(A)
        dp, tracks = {}, []

        for r, x in enumerate(A):
            old, dp = dp, {(x, x): r}
            g = m = x

            for (d, mask), lo in old.items():
                g, m = gcd(g, d), m & mask
                dp[g, m] = lo

            hi = r + 1
            for (g, m), lo in dp.items():
                if g == m:
                    # Valid starts [lo, hi)
                    for E, L, H in tracks:
                        if L[-1] <= lo and H[-1] <= hi:
                            break
                    else:
                        E, L, H = [], [], []
                        tracks.append((E, L, H))

                    E.append(r)
                    L.append(lo)
                    H.append(hi)
                hi = lo

        def ranks(X):
            freq = [0] * (N + 1)
            for x in X:
                freq[x] += 1
            return list(accumulate(freq))

        ans = [0] * len(queries)

        for E, L, H in tracks:
            end = ranks(E)

            for X, sign in ((H, 1), (L, -1)):
                cut = ranks(X)
                S = list(accumulate(X, initial=0))

                for i, (l, r) in enumerate(queries):
                    a, b = cut[l], end[r]
                    if a < b:
                        ans[i] += sign * (S[b] - S[a] - (b-a)*l)

        return ans