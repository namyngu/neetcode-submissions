class Solution {
    public int minimumSpanningTree(List<List<Integer>> edges, int n) {
        PriorityQueue<List<Integer>> minHeap = new PriorityQueue<>((a, b) -> a.get(2) - b.get(2));
        for (List<Integer> edge : edges) {
            minHeap.add(edge);
        }
        int addedEdges = 0;       // # of edges added to MST.
        int res = 0;
        UnionFind uf = new UnionFind(n);
        while (addedEdges < n && !minHeap.isEmpty()) {
            List<Integer> edge = minHeap.poll();
            int n1 = edge.get(0), n2 = edge.get(1), w = edge.get(2);
            if (!uf.union(n1, n2)) {
                continue;
            }
            addedEdges++;
            res += w;
        }

        return addedEdges == n - 1 ? res : -1;
    }
}

class UnionFind {
    Map<Integer, Integer> parent;
    Map<Integer, Integer> rank;

    public UnionFind(int n) {
        parent = new HashMap<>();
        rank = new HashMap<>();     // rank == height of tree
        for (int i = 0; i < n; i++) {
            parent.put(i, i);
            rank.put(i, 0);
        }
    }

    // find the root of x
    public int find(int x) {
        int p = parent.get(x);
        if (p == x) {
            return x;
        }
        parent.put(x, find(p));     // path compression
        return parent.get(x);
    }

    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false;
        }

        if (rank.get(rootX) < rank.get(rootY)) {
            parent.put(rootX, rootY);   // connect x to y
        }
        else if (rank.get(rootX) > rank.get(rootY)) {
            parent.put(rootY, rootX);
        }
        else {
            parent.put(rootX, rootY);               // connect tree x to tree y.
            rank.put(rootY, rank.get(rootY) + 1);   // increment height of y by 1
        }
        return true;
    }
}
