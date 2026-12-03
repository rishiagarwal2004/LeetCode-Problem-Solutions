import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // 1. Assign unique group IDs to items that belong to no group (-1)
        int groupId = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupId++;
            }
        }

        // 2. Initialize graphs and indegree arrays for items and groups
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupId];
        for (int i = 0; i < groupId; i++) {
            groupGraph.add(new ArrayList<>());
        }

        for (int curr = 0; curr < n; curr++) {
            for (int prev : beforeItems.get(curr)) {
                itemGraph.get(prev).add(curr);
                itemIndegree[curr]++;

                if (group[prev] != group[curr]) {
                    groupGraph.get(group[prev]).add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        // 3. Topologically sort both groups and items
        List<Integer> groupOrder = topologicalSort(groupGraph, groupIndegree);
        List<Integer> itemOrder = topologicalSort(itemGraph, itemIndegree);

        if (groupOrder.isEmpty() || itemOrder.isEmpty()) {
            return new int[0];
        }

        // 4. Bucket sorted items by their group
        List<List<Integer>> itemsByGroup = new ArrayList<>();
        for (int i = 0; i < groupId; i++) {
            itemsByGroup.add(new ArrayList<>());
        }
        for (int item : itemOrder) {
            itemsByGroup.get(group[item]).add(item);
        }

        // 5. Build final answer following the valid group order
        int[] result = new int[n];
        int idx = 0;
        for (int grp : groupOrder) {
            for (int item : itemsByGroup.get(grp)) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topologicalSort(List<List<Integer>> graph, int[] indegree) {
        List<Integer> order = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < indegree.length; i++) {
            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        while (!queue.isEmpty()) {
            int curr = queue.poll();
            order.add(curr);

            for (int next : graph.get(curr)) {
                indegree[next]--;
                if (indegree[next] == 0) {
                    queue.offer(next);
                }
            }
        }

        return order.size() == indegree.length ? order : new ArrayList<>();
    }
}
