import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> adj = new HashMap<>();
        Map<Integer, Integer> degreeDiff = new HashMap<>(); // outDegree - inDegree

        for (int[] pair : pairs) {
            int u = pair[0];
            int v = pair[1];
            adj.computeIfAbsent(u, k -> new ArrayDeque<>()).addLast(v);
            degreeDiff.put(u, degreeDiff.getOrDefault(u, 0) + 1);
            degreeDiff.put(v, degreeDiff.getOrDefault(v, 0) - 1);
        }

        // Find start node: look for outDegree - inDegree == 1, otherwise default to pairs[0][0]
        int startNode = pairs[0][0];
        for (Map.Entry<Integer, Integer> entry : degreeDiff.entrySet()) {
            if (entry.getValue() == 1) {
                startNode = entry.getKey();
                break;
            }
        }

        // Iterative Hierholzer's algorithm to avoid recursion stack overflow (N <= 10^5)
        List<Integer> path = new ArrayList<>();
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int curr = stack.peek();
            Deque<Integer> neighbors = adj.get(curr);
            if (neighbors != null && !neighbors.isEmpty()) {
                stack.push(neighbors.pollLast());
            } else {
                path.add(stack.pop());
            }
        }

        // Reverse path and build the result pairs
        Collections.reverse(path);
        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}
