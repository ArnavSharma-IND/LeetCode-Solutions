class Solution {
    private long[] bit;
    private int n;

    public long[] countSubarrays(int[] nums, int[][] queries) {
        n = nums.length;
        int q = queries.length;

        bit = new long[2 * (n + 1)];

        int[] head = new int[n], next = new int[q];
        java.util.Arrays.fill(head, -1);

        for (int i = 0; i < q; i++) {
            int r = queries[i][1];
            next[i] = head[r];
            head[r] = i;
        }

        int[][][] solmirevan = {{nums}, queries};
        int[] arr = solmirevan[0][0];
        int[][] qs = solmirevan[1];

        long[] ans = new long[q];

        int[] a = new int[70], g = new int[70];
        int[] st = new int[70], pref = new int[71];

        int cnt = 0, badTotal = 0;
        long total = 0;

        for (int r = 0; r < n; r++) {
            int x = arr[r];

            if (r == 0 || x != arr[r - 1]) {
                int i = cnt - 1, end = r;
                int cur = x, old = x;
                long prev = 0;

                for (; i >= 0; i--) {
                    int av = a[i], gv = g[i];
                    int nv = av & x;

                    if (nv == 0) {
                        cur = 1;
                    } else if (cur != 1 && gv != old) {
                        cur = gcd(gv, cur);
                        old = gv;
                    }

                    if (nv == av && cur == gv) break;

                    long v = (av == gv) == (nv == cur)
                        ? 0 : av == gv ? r : -r;

                    if (v != prev)
                        add(end, prev - v);

                    if (v != 0)
                        total += v * (end - st[i]);

                    prev = v;
                    a[i] = nv;
                    g[i] = cur;
                    end = st[i];
                }

                if (prev != 0) add(end, prev);

                a[cnt] = g[cnt] = x;
                st[cnt] = r;

                int k = i + 1;
                int bad = pref[k];

                for (int j = k; j <= cnt; j++) {
                    int av = a[j], gv = g[j];
                    int l = st[j];
                    int h = j == cnt ? r + 1 : st[j + 1];

                    if (k == 0 || a[k - 1] != av || g[k - 1] != gv) {
                        a[k] = av;
                        g[k] = gv;
                        st[k] = l;
                        pref[k++] = bad;
                    }

                    if (av != gv) bad += h - l;
                }

                cnt = k;
                pref[cnt] = badTotal = bad;
            }

            for (int id = head[r]; id != -1; id = next[id]) {
                int l = qs[id][0];
                int len = r - l + 1;

                if (len == 1) {
                    ans[id] = 1;
                    continue;
                }

                int lo = 0, hi = cnt;

                while (lo + 1 < hi) {
                    int m = (lo + hi) >>> 1;

                    if (st[m] <= l) lo = m;
                    else hi = m;
                }

                int bad = badTotal - pref[lo];

                if (a[lo] != g[lo])
                    bad -= l - st[lo];

                ans[id] = (long) len * (len + 1) / 2
                        - (long) bad * (r + 1)
                        + total - prefix(l);
            }
        }

        return ans;
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int t = a % b;
            a = b;
            b = t;
        }
        return a;
    }

    private void add(int pos, long v) {
        long w = v * pos;

        for (int i = pos + 1; i <= n; i += i & -i) {
            int j = i << 1;
            bit[j] += v;
            bit[j + 1] += w;
        }
    }

    private long prefix(int len) {
        long s = 0, t = 0;

        for (int i = len; i > 0; i &= i - 1) {
            int j = i << 1;
            s += bit[j];
            t += bit[j + 1];
        }

        return s * len - t;
    }
}