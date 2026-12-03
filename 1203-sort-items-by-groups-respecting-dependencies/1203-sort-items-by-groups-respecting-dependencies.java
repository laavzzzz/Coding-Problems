import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign each ungrouped item (-1) a new unique group id
        int groupCount = m;
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = groupCount++;
            }
        }

        // Build item-level graph (dependencies within the same final group)
        // and group-level graph (dependencies crossing groups)
        List<List<Integer>> itemGraph = new ArrayList<>();
        int[] itemIndegree = new int[n];
        for (int i = 0; i < n; i++) itemGraph.add(new ArrayList<>());

        List<List<Integer>> groupGraph = new ArrayList<>();
        int[] groupIndegree = new int[groupCount];
        for (int i = 0; i < groupCount; i++) groupGraph.add(new ArrayList<>());

        for (int i = 0; i < n; i++) {
            for (int before : beforeItems.get(i)) {
                if (group[before] == group[i]) {
                    // same group: item-level dependency
                    itemGraph.get(before).add(i);
                    itemIndegree[i]++;
                } else {
                    // different group: group-level dependency
                    groupGraph.get(group[before]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, groupCount);
        if (groupOrder == null) return new int[0];

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder == null) return new int[0];

        // bucket items by group, preserving the item-level topological order
        Map<Integer, List<Integer>> itemsByGroup = new HashMap<>();
        for (int item : itemOrder) {
            itemsByGroup.computeIfAbsent(group[item], k -> new ArrayList<>()).add(item);
        }

        int[] result = new int[n];
        int idx = 0;
        for (int g : groupOrder) {
            List<Integer> items = itemsByGroup.getOrDefault(g, Collections.emptyList());
            for (int item : items) {
                result[idx++] = item;
            }
        }

        return result;
    }

    private List<Integer> topoSort(List<List<Integer>> graph, int[] indegree, int count) {
        Queue<Integer> queue = new LinkedList<>();
        for (int i = 0; i < count; i++) {
            if (indegree[i] == 0) queue.offer(i);
        }

        List<Integer> order = new ArrayList<>();
        while (!queue.isEmpty()) {
            int node = queue.poll();
            order.add(node);
            for (int next : graph.get(node)) {
                indegree[next]--;
                if (indegree[next] == 0) queue.offer(next);
            }
        }

        return order.size() == count ? order : null; // null signals a cycle
    }
}