class Solution {

    int[] parent;
    int[] rank;

    public int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    public void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) return;

        if (rank[rootX] < rank[rootY]) {
            parent[rootX] = rootY;
        } 
        else if (rank[rootX] > rank[rootY]) {
            parent[rootY] = rootX;
        } 
        else {
            parent[rootY] = rootX;
            rank[rootX]++;
        }
    }

    public boolean[] friendRequests(
        int n, int[][] restrictions, int[][] requests) {

        parent = new int[n];
        rank = new int[n];

        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {

            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = find(u);
            int rootV = find(v);

            boolean valid = true;

            // Check all restrictions
            for (int[] restriction : restrictions) {

                int x = find(restriction[0]);
                int y = find(restriction[1]);

                // Would merging rootU and rootV
                // violate this restriction?
                if ((rootU == x && rootV == y) ||
                    (rootU == y && rootV == x)) {

                    valid = false;
                    break;
                }
            }

            if (valid) {
                union(rootU, rootV);
                result[i] = true;
            } 
            else {
                result[i] = false;
            }
        }

        return result;
    }
}
