class Solution {
    List<Integer> result;
    List<int[]>[] adj; // adj[u] = list of {neighbor, edgeIndex}
    int[] diff;

    public List<Integer> minimumFlips(int n, int[][] edges, String start, String target) {
        result = new ArrayList<>();

        // Step 1: Compute diff array
        diff = new int[n];
        int needFlip = 0;
        for (int i = 0; i < n; i++) {
            diff[i] = (start.charAt(i) - '0') ^ (target.charAt(i) - '0');
            needFlip += diff[i];
        }

        // Step 2: If odd number of nodes need flip, impossible
        if (needFlip % 2 == 1) {
            return Arrays.asList(-1);
        }

        // Edge case: single node that doesn't need flip
        if (n == 1) {
            return result; // empty list
        }

        // Step 3: Build adjacency list with edge indices
        adj = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
        }
        for (int i = 0; i < edges.length; i++) {
            int u = edges[i][0], v = edges[i][1];
            adj[u].add(new int[]{v, i});
            adj[v].add(new int[]{u, i});
        }
        dfs(0, -1, -1);
        Collections.sort(result);
        return result;
    }

    private void dfs(int node, int parent, int parentEdge) {
        // Process all children first (post-order)
        for (int[] next : adj[node]) {
            int child = next[0];
            int edgeIdx = next[1];
            if (child != parent) {
                dfs(child, node, edgeIdx);
            }
        }

        // After processing children, check if this node needs to flip
        // If yes, toggle the edge to parent (which flips this node and parent)
        if (diff[node] == 1 && parent != -1) {
            result.add(parentEdge);
            diff[node] ^= 1;
            diff[parent] ^= 1;
        }
    }
}
