// Topological sort.
// Have a hashmap that maps course to index
class Solution {
    Map<Integer, Integer> courseToIndex;        // node -> i
    List<Integer> topSort;
    Set<Integer> visited;
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        courseToIndex = new HashMap<>();
        // build adj list.
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] prereq : prerequisites) {
            adj.get(prereq[0]).add(prereq[1]);
        }

        // compute topological sort.
        visited = new HashSet<>();
        topSort = new ArrayList<>();
        for (int i = 0; i < numCourses; i++) {
            postorder(i, adj);
        }
        Collections.reverse(topSort);

        // store the index location of each course.
        for (int i = 0; i < numCourses; i++) {
            courseToIndex.put(topSort.get(i), i);
        }

        // compute result
        List<Boolean> res = new ArrayList<>();
        for (int i = 0; i < queries.length; i++) {
            int prereq = queries[i][0], course = queries[i][1];
            if (courseToIndex.get(prereq) < courseToIndex.get(course)) {
                if (dfs(prereq, course, adj)) {
                    res.add(true);
                }
                else {
                    res.add(false);
                }   
            }
            else {
                res.add(false);
            }
        }
        return res;
    }

    public boolean dfs(int n1, int target, Map<Integer, List<Integer>> adj) {
        if (n1 == target) {
            return true;
        }
        for (int neigh : adj.get(n1)) {
            if (dfs(neigh, target, adj)) {
                return true;
            }
        }
        return false;
    }

    public void postorder(int node, Map<Integer, List<Integer>> adj) {
        if (visited.contains(node)) {
            return;
        }
        visited.add(node);
        for (int neigh : adj.get(node)) {
            postorder(neigh, adj);
        }
        topSort.add(node);  
    }
}


