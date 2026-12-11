// Need to return a list of critical edges and a list of pseudo critical edges (specifically their index).
// Kruskals + brute force
class Solution {
    public List<List<Integer>> findCriticalAndPseudoCriticalEdges(int n, int[][] edges) {
        List<List<Integer>> edgeList = new ArrayList<>();       // [n1, n2, w, i]
        for (int i = 0; i < edges.length; i++) {
            List<Integer> edge = new ArrayList<>(List.of(edges[i][0], edges[i][1], edges[i][2], i));
            edgeList.add(edge);
        }
        int mst_w = computeMST(n, edgeList);
        System.out.println("mst_w = " + mst_w);

        // loop through each edge and compute mst without the edge, then with the edge.
        List<Integer> critical = new ArrayList<>();
        List<Integer> pseudo = new ArrayList<>();
        for (int i = 0; i < edges.length; i++) {

            // 1. must include edge in mst calculation
            List<List<Integer>> copyEdges = new ArrayList<>(edgeList);
            List<Integer> removedEdge = copyEdges.get(i);
            copyEdges.remove(i);
            if (computeMST(n, copyEdges, edges[i]) > mst_w) {
                // edge is not critical or pseudo critical.
                continue;
            }
            
            // 2. Don't include edge in mst calculation
            if (computeMST(n, copyEdges) > mst_w) {
                critical.add(removedEdge.get(3));
            }
            else {
                pseudo.add(removedEdge.get(3));
            }

        }

        List<List<Integer>> res = new ArrayList<>();
        res.add(critical);
        res.add(pseudo);
        return res;
    }
}

public int computeMST(int n, List<List<Integer>> edges) {
    // compute MST weight
    Queue<List<Integer>> minHeap = new PriorityQueue<>((a, b) -> (a.get(2) - b.get(2)));       // [n1, n2, w, i]
    for (List<Integer> edge : edges) {
        minHeap.add(edge);
    }
    UnionFind uf = new UnionFind(n);
    int mst_w = 0;
    while (uf.n > 1 && !minHeap.isEmpty()) {
        List<Integer> cur = minHeap.poll();
        int n1 = cur.get(0), n2 = cur.get(1), w = cur.get(2), i = cur.get(3);
        if (!uf.union(n1, n2)) {
            continue;
        }
        mst_w += w;
    }
    return (uf.n > 1) ? Integer.MAX_VALUE : mst_w;
}

// Force include edge.
public int computeMST(int n, List<List<Integer>> edges, int[] includeEdge) {
    // compute MST weight
    Queue<List<Integer>> minHeap = new PriorityQueue<>((a, b) -> (a.get(2) - b.get(2)));       // [n1, n2, w, i]
    for (List<Integer> edge : edges) {
        minHeap.add(edge);
    }
    UnionFind uf = new UnionFind(n);
    int mst_w = 0;
    
    // force to include this edge.
    uf.union(includeEdge[0], includeEdge[1]);
    mst_w += includeEdge[2];

    while (uf.n > 1) {
        List<Integer> cur = minHeap.poll();
        int n1 = cur.get(0), n2 = cur.get(1), w = cur.get(2), i = cur.get(3);
        if (!uf.union(n1, n2)) {
            continue;
        }
        mst_w += w;
    }
    return mst_w;
}

class UnionFind {
    Map<Integer, Integer> parent;
    Map<Integer, Integer> height;
    int n;      // no. of components

    public UnionFind(int n) {
        this.n = n;
        parent = new HashMap<>();
        height = new HashMap<>();

        for (int i = 0; i < n; i++) {
            parent.put(i, i);
            height.put(i, 0);
        }
    }

    // find root of  x
    public int find(int x) {
        int p = parent.get(x);
        if (x == p) {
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