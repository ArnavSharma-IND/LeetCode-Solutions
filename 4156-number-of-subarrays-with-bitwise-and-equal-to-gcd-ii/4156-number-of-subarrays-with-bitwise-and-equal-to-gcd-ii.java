class Solution {
    int n;
    long[] b1, c1;

    int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }

    void add(long[] b, int i, long x) {
        while (i <= n) {
            b[i] += x;
            i += i & -i;
        }
    }

    long sum(long[] b, int i) {
        long ot = 0;

        while (i > 0) {
            ot += b[i];
            i -= i & -i;
        }

        return ot;
    }

    void nxt(int i, int j, long x) {
        i++;
        j++;

        add(b1, i, x);
        add(b1, j + 1, -x);

        add(c1, i, x * (i - 1));
        add(c1, j + 1, -x * j);
    }

    long pf(int i) {
        i++;
        return sum(b1, i) * i - sum(c1, i);
    }

    public long[] countSubarrays(int[] nums, int[][] queries) {
        n = nums.length;

        b1 = new long[n + 2];
        c1 = new long[n + 2];

        int q = queries.length;
        long[] ot = new long[q];

        int[][] o = new int[q][3];

        for (int i = 0; i < q; i++) {
            o[i][0] = queries[i][1];
            o[i][1] = queries[i][0];
            o[i][2] = i;
        }

        Arrays.sort(o, (a, b) -> Integer.compare(a[0], b[0]));

        ArrayList<int[]> p = new ArrayList<>();
        int k = 0;

        for (int i = 0; i < n; i++) {
            ArrayList<int[]> l = new ArrayList<>();
            l.add(new int[]{nums[i], nums[i], 1});

            for (int j = 0; j < p.size(); j++) {
                int a = p.get(j)[0] & nums[i];
                int b = gcd(p.get(j)[1], nums[i]);
                int c = p.get(j)[2];

                int[] last = l.get(l.size() - 1);

                if (last[0] == a && last[1] == b) {
                    last[2] += c;
                } else {
                    l.add(new int[]{a, b, c});
                }
            }

            int left = 0, j = 0;

            while (j < l.size()) {
                int c = l.get(j)[2];

                int pr1 = i - left - c + 1;
                int pr2 = i - left;

                if (l.get(j)[0] == l.get(j)[1]) {
                    nxt(pr1, pr2, 1);
                }

                left += c;
                j++;
            }

            p = l;

            while (k < q && o[k][0] == i) {
                int pr = o[k][1];
                int idx = o[k][2];

                ot[idx] = pf(i) - pf(pr - 1);
                k++;
            }
        }

        return ot;
    }
}