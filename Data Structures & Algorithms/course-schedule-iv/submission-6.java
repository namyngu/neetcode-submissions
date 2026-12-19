// Use DFS with Memoisation technique
// Time: O(q×(v+e))
// Time taken: 30:46

class Solution {
    List<Boolean> res;
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        // build adj list
        Map<Integer, List<Integer>> adj = new HashMap<>();
        for (int i = 0; i < numCourses; i++) {
            adj.put(i, new ArrayList<>());
        }
        for (int[] prereq : prerequisites) {
            adj.get(prereq[0]).add(prereq[1]);
        }

        res = new ArrayList<>();
        int[][] memo = new int[numCourses][numCourses];     // can't be a boolean array as there are 3 states (T, F and not visited)
        for (int i = 0; i < memo.length; i++) {
            for (int j = 0; j < memo[i].length; j++) {
                memo[i][j] = -1;
            }
        }

        for (int[] query : queries) {
            res.add(dfs(query[0], query[1], memo, adj));
        }
        return res;
    }

    // preorder dfs
    public boolean dfs(int p, int c, int[][] memo, Map<Integer, List<Integer>> adj) {
        // p = prereq, c = course
        if (memo[p][c] != -1) {
            return memo[p][c] == 1 ? true : false;
        }

        for (int neigh : adj.get(p)) {
            memo[p][neigh] = 1;
            if (neigh == c) {
                return true;
            }
            if (dfs(neigh, c, memo, adj)) {
                memo[p][c] = 1;
                return true;
            }
        }
        memo[p][c] = 0;
        return false;
    }
}