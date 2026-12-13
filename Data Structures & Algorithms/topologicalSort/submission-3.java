class Solution {
    Set<Integer> visited;
    List<Integer> res;
    public List<Integer> topologicalSort(int n, int[][] edges) {
        // build adj list.
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < n; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] edge : edges) {
            adj.get(edge[0]).add(edge[1]);
        }

        visited = new HashSet<>();
        res = new ArrayList<>();
        Set<Integer> curPath = new HashSet<>();
        for (int i = 0; i < n; i++) {
            if(!postorder(i, adj, curPath)) {
                return new ArrayList<>();
            }
        }

        Collections.reverse(res);
        return res;
    }

    // curPath are the nodes visited on this path - used for cycle detection.
    public boolean postorder(int node, Map<Integer, List<Integer>> adj, Set<Integer> curPath) {
        if (curPath.contains(node)) {
            // cycle detection
            return false;
        }
        if (visited.contains(node)) {
            return true;
        }
        visited.add(node);
        curPath.add(node);
        for (int neigh : adj.get(node)) {
            if (!postorder(neigh, adj, curPath)) {
                return false;
            }
        }
        res.add(node);
        curPath.remove(node);
        return true;
    }
}
