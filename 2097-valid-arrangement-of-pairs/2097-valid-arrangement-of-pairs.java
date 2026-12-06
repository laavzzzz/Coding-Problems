import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, Deque<Integer>> graph = new HashMap<>();
        Map<Integer, Integer> indegree = new HashMap<>();
        Map<Integer, Integer> outdegree = new HashMap<>();

        for (int[] pair : pairs) {
            int start = pair[0], end = pair[1];
            graph.computeIfAbsent(start, k -> new ArrayDeque<>()).addLast(end);
            outdegree.merge(start, 1, Integer::sum);
            indegree.merge(end, 1, Integer::sum);
        }

        // Find the start node: the one with outdegree = indegree + 1
        // (if none exists, the graph has an Eulerian circuit, so any
        // node with edges works as the start)
        int startNode = pairs[0][0];
        for (int node : outdegree.keySet()) {
            int out = outdegree.getOrDefault(node, 0);
            int in = indegree.getOrDefault(node, 0);
            if (out - in == 1) {
                startNode = node;
                break;
            }
        }

        // Hierholzer's algorithm: iterative to avoid stack overflow on
        // large inputs (up to 1e5 edges)
        Deque<Integer> stack = new ArrayDeque<>();
        List<Integer> path = new ArrayList<>();
        stack.push(startNode);

        while (!stack.isEmpty()) {
            int node = stack.peek();
            Deque<Integer> neighbors = graph.get(node);
            if (neighbors != null && !neighbors.isEmpty()) {
                int next = neighbors.pollFirst();
                stack.push(next);
            } else {
                path.add(stack.pop());
            }
        }

        // path is built in reverse order (post-order of the traversal),
        // so reverse it to get the correct edge sequence
        Collections.reverse(path);

        int[][] result = new int[pairs.length][2];
        for (int i = 0; i < pairs.length; i++) {
            result[i][0] = path.get(i);
            result[i][1] = path.get(i + 1);
        }

        return result;
    }
}