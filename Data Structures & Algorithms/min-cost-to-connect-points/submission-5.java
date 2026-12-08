// Kruskal's Method
class Solution {
    public int minCostConnectPoints(int[][] points) {
        Queue<int[]> minHeap = new PriorityQueue<>((a, b) -> a[0] - b[0]);            // w, n1, n2
        for (int i = 0; i < points.length; i++) {
            for (int j = i; j < points.length; j++) {
                int dist = Math.abs(points[i][0] - points[j][0]) +
                           Math.abs(points[i][1] - points[j][1]);
                minHeap.add(new int[]{dist, i, j});
            }
        }
        
        int res = 0;
        UnionFind uf = new UnionFind(points.length);
        while (uf.numOfComponents > 1) {
            int[] cur = minHeap.poll();
            int w = cur[0], n1 = cur[1], n2 = cur[2];
            if (!uf.union(n1, n2)) {
                continue;
            }
            res += w;
        }
        return res;
    }
}

class UnionFind {
    Map<Integer, Integer> parent;
    Map<Integer, Integer> height;
    int numOfComponents;

    public UnionFind(int n) {
        numOfComponents = n;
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

    // Union x and y
    public boolean union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);

        if (rootX == rootY) {
            return false;
        }

        if (rootX < rootY) {
            parent.put(rootX, rootY);
        }
        else if (rootX > rootY) {
            parent.put(rootY, rootX);
        }
        else {
            parent.put(rootY, rootX);
            height.put(rootX, height.get(rootX) + 1);
        }
        numOfComponents--;
        return true;
    }
}
