class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;

        boolean[] result = new boolean[requests.length];

        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0];
            int v = requests[i][1];
            int ru = find(u);
            int rv = find(v);

            if (ru == rv) {
                // already in the same component, trivially successful
                result[i] = true;
                continue;
            }

            // check if merging ru's and rv's components would violate
            // any restriction
            boolean violates = false;
            for (int[] r : restrictions) {
                int rx = find(r[0]);
                int ry = find(r[1]);
                if ((rx == ru && ry == rv) || (rx == rv && ry == ru)) {
                    violates = true;
                    break;
                }
            }

            if (!violates) {
                parent[ru] = rv; // union
                result[i] = true;
            } else {
                result[i] = false;
            }
        }

        return result;
    }

    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]); // path compression
        }
        return parent[x];
    }
}