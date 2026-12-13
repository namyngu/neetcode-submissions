// Topological Sort Method.

class Solution {
    Set<Integer> visited;
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // build adj list
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int i = 0; i < prerequisites.length; i++) {
            List<Integer> neighbours = adj.get(prerequisites[i][0]);
            neighbours.add(prerequisites[i][1]);
        }

        // check if each course can be finished.
        visited = new HashSet<>();
        for (int i = 0; i < numCourses; i++) {
            Set<Integer> curPath = new HashSet<>(); // nodes visited in current path (cycle detection)
            if (!postorder(i, adj, curPath)) {
                return false;
            }
        }
        return true;
    }

    public boolean postorder(int node, Map<Integer, List<Integer>> adj, Set<Integer> curPath) {
        if (curPath.contains(node)) {
            return false;   // cycle detected
        }
        if (visited.contains(node)) {
            return true;
        }
        curPath.add(node);
        for (int neigh : adj.get(node)) {
            if (!postorder(neigh, adj, curPath)) {
                return false;       // cycle detected
            }
        }
        visited.add(node);
        curPath.remove(node);
        return true;
    }
}
