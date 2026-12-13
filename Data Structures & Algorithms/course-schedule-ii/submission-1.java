// Topological Sort.
// Time taken 18:11
class Solution {
    List<Integer> topSort;
    Set<Integer> visited;
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        // build adj list
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] prerequisite : prerequisites) {
            adj.get(prerequisite[0]).add(prerequisite[1]);
        }

        // compute topological sort.
        topSort = new ArrayList<>();
        visited = new HashSet<>();
        for (int i = 0; i < numCourses; i++) {
            if (!postorder(i, adj, new HashSet<>())) {
                return new int[]{};
            }
        }

        // Collections.reverse(topSort);
        int[] res = new int[numCourses];
        for (int i = 0; i < numCourses; i++) {
            res[i] = topSort.get(i);
        }
        return res;
    }

    public boolean postorder(int node, Map<Integer, List<Integer>> adj, Set<Integer> curPath) {
        if (curPath.contains(node)) {
            return false;       // cycle detected
        }
        if (visited.contains(node)) {
            return true;        // already computed this course.
        }
        curPath.add(node);
        for (int neigh : adj.get(node)) {
            if (!postorder(neigh, adj, curPath)) {
                return false;
            }
        }
        visited.add(node);
        curPath.remove(node);
        topSort.add(node);
        return true;
    }
}
