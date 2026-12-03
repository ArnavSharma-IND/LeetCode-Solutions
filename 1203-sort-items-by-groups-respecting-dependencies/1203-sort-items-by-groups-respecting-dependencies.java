import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }

        // Step 2: Initialize graphs
        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        // Step 3: Build both graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency: group[prev] -> group[i]
                if (group[prev] != group[i]) {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 4: Topological sort groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree, m);

        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Step 5: Topological sort items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree, n);

        if (itemOrder.size() != n) {
            return new int[0];
        }

        // Step 6: Group items according to group order
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // Step 7: Construct final answer
        int[] result = new int[n];
        int index = 0;

        for (int g : groupOrder) {
            for (int item : groupedItems.get(g)) {
                result[index++] = item;
            }
        }

        return result;
    }

    // Kahn's Algorithm
    private List<Integer> topologicalSort(
            List<List<Integer>> graph,
            int[] indegree,
            int nodes) {

        Queue<Integer> queue = new LinkedList<>();
        List<Integer> order = new ArrayList<>();

        // Add all nodes with indegree 0
        for (int i = 0; i < nodes; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {

            int node = queue.poll();
            order.add(node);

            for (int neighbor : graph.get(node)) {

                indegree[neighbor]--;

                if (indegree[neighbor] == 0) {
                    queue.offer(neighbor);
                }
            }
        }

        return order;
    }
}
