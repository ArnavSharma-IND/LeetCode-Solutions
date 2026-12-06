
import java.util.*;

class Solution {

    Map<Integer, Deque<Integer>> graph = new HashMap<>();
    List<Integer> path = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        Map<Integer, Integer> in = new HashMap<>();
        Map<Integer, Integer> out = new HashMap<>();

        // Build directed graph
        for (int[] pair : pairs) {

            int u = pair[0];
            int v = pair[1];

            graph.computeIfAbsent(u, k -> new ArrayDeque<>()).add(v);

            out.put(u, out.getOrDefault(u, 0) + 1);
            in.put(v, in.getOrDefault(v, 0) + 1);
        }

        // Find starting vertex
        int start = pairs[0][0];

        for (int node : out.keySet()) {

            if (out.get(node) - in.getOrDefault(node, 0) == 1) {
                start = node;
                break;
            }
        }

        // Find Eulerian path
        dfs(start);

        // Reverse the path
        Collections.reverse(path);

        // Convert vertices into pairs
        int[][] ans = new int[pairs.length][2];

        for (int i = 0; i < pairs.length; i++) {
            ans[i][0] = path.get(i);
            ans[i][1] = path.get(i + 1);
        }

        return ans;
    }

    private void dfs(int node) {

        Deque<Integer> edges = graph.get(node);

        while (edges != null && !edges.isEmpty()) {

            int next = edges.pollFirst();

            dfs(next);
        }

        path.add(node);
    }
}
