// Need to return a list of critical edges and a list of pseudo critical edges (specifically their index).
// Kruskals + brute force
class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        // 1. Compute MST
        int mst_w = computeMST(n, edges);

        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();
        // 2. At each edge check if it's a critical or pseudo critical edge.
        for (int i = 0; i < edges.length; i++) {
            int[] edge = new int[]{edges[i][0], edges[i][1], edges[i][2], i};       // [n1, n2, w, i]
            
            // 2a. Compute MST including this edge.
            if (computeMSTWithEdge(n, edges, edge) > mst_w) {
                continue;
            }

            // 2b. Compute MST excluding this edge.
            int[][] copyEdges = new int[edges.length - 1][3];
            for (int j = 0, k = 0; j < edges.length; j++) {
                if (j != i) {
                    copyEdges[k] = edges[j];
                    k++;
                }
            }

            if (computeMST(n, copyEdges) > mst_w) {     // remember n is no. of nodes which is the same.
                // if mst_w increases when you exclude this edge then it must be a critical edge.
                critical.add(edge[3]);
            }
            else {
                pseudo.add(edge[3]);
            }
        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(critical);
        res.add(pseudo);
        return res;
    }

    public int computeMST(int n, int[][] edges) {
        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);        // [n1, n2, w, i]
        for (int i = 0; i < edges.length; i++) {
            minHeap.add(new int[]{edges[i][0], edges[i][1], edges[i][2], i});
        }

        int totalW = 0;
        UnionFind uf = new UnionFind(n);
        while (!minHeap.isEmpty() && uf.n > 1) {
            int[] edge = minHeap.poll();
            int n1 = edge[0], n2 = edge[1], w = edge[2], i = edge[3];
            if (uf.union(n1, n2)) {
                totalW += w;
            }
        }

        // if no valid solution return max value else return totalW
        return uf.n == 1 ? totalW : Integer.MAX_VALUE;
    }

    public int computeMSTWithEdge(int n, int[][] edges, int[] includeEdge) {
        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[2] - b[2]);        // [n1, n2, w, i]
        for (int i = 0; i < edges.length; i++) {
            if (i == includeEdge[3]) {
                continue;
            }
            minHeap.add(new int[]{edges[i][0], edges[i][1], edges[i][2], i});
        }

        int totalW = 0;
        UnionFind uf = new UnionFind(n);

        // include edge
        uf.union(includeEdge[0], includeEdge[1]);
        totalW += includeEdge[2];

        while (!minHeap.isEmpty() && uf.n > 1) {
            int[] edge = minHeap.poll();
            int n1 = edge[0], n2 = edge[1], w = edge[2], i = edge[3];
            if (uf.union(n1, n2)) {
                totalW += w;
            }
        }

        // if no valid solution return max value else return totalW
        return uf.n == 1 ? totalW : Integer.MAX_VALUE;
    }
}

class UnionFind {
    Map<Integer, Integer> parent;
    Map<Integer, Integer> height;
    int n;

    public UnionFind(int n) {
        this.n = n;
        parent = new HashMap<>();
        height = new HashMap<>();
        for (int i = 0; i < n; i++) {
            parent.put(i, i);
            height.put(i, 0);
        }
    }

    // find root of x
    public int find(int x) {
        int p = parent.get(x);
        if (p == x) {
            return x;
        }
        parent.put(x, find(p));
        return parent.get(x);
    }

    // union x and y
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false;
        }

        if (height.get(rootX) < height.get(rootY)) {
            parent.put(rootX, rootY);
        }
        else if (height.get(rootX) > height.get(rootY)) {
            parent.put(rootY, rootX);
        }
        else {
            parent.put(rootY, rootX);
            height.put(rootX, height.get(rootX) + 1);
        }

        n--;
        return true;
    }
}