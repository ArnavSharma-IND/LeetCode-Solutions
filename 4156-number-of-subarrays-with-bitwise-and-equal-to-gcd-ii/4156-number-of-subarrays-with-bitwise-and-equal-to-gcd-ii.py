from math import gcd

class Solution:
    def countSubarrays(self, nums, queries):
        n = len(nums)
        q = len(queries)

        b1 = [0] * (n + 2)
        c1 = [0] * (n + 2)

        def add(b, i, x):
            while i <= n:
                b[i] += x
                i += i & -i

        def sm(b, i):
            ot = 0
            while i > 0:
                ot += b[i]
                i -= i & -i
            return ot

        def nxt(i, j, x):
            i += 1
            j += 1

            add(b1, i, x)
            add(b1, j + 1, -x)

            add(c1, i, x * (i - 1))
            add(c1, j + 1, -x * j)

        def pf(i):
            i += 1
            return sm(b1, i) * i - sm(c1, i)

        o = []

        for i in range(q):
            o.append([queries[i][1], queries[i][0], i])

        o.sort()

        ot = [0] * q
        p = []
        k = 0

        for i in range(n):
            l = [[nums[i], nums[i], 1]]

            for j in range(len(p)):
                a = p[j][0] & nums[i]
                b = gcd(p[j][1], nums[i])
                c = p[j][2]

                if l[-1][0] == a and l[-1][1] == b:
                    l[-1][2] += c
                else:
                    l.append([a, b, c])

            left = 0
            j = 0

            while j < len(l):
                c = l[j][2]

                pr1 = i - left - c + 1
                pr2 = i - left

                if l[j][0] == l[j][1]:
                    nxt(pr1, pr2, 1)

                left += c
                j += 1

            p = l

            while k < q and o[k][0] == i:
                pr = o[k][1]
                idx = o[k][2]

                ot[idx] = pf(i) - pf(pr - 1)
                k += 1

        return ot