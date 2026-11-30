class Solution {
    public int minCostConnectPoints(int[][] points) {
        int totalC = 0;
        // build adj list
        Map<List<Integer>, List<List<Integer>>> adj = new HashMap<>();    //src -> [dest, c]
        for (int[] point : points) {
            // initialize all points.
            adj.put(new ArrayList<>(List.of(point[0], point[1])), new ArrayList<>());
        }
        for (int i = 0; i < points.length; i++) {
            for (int j = i; j < points.length; j++) {
                List<Integer> src = new ArrayList<>(List.of(points[i][0], points[i][1])); 
                List<Integer> dest = new ArrayList<>(List.of(points[j][0], points[j][1])); 
                int c = Math.abs(src.get(0) - dest.get(0)) + Math.abs(src.get(1) - dest.get(1));
                
                adj.get(src).add(new ArrayList<>(List.of(dest.get(0), dest.get(1), c)));
                adj.get(dest).add(new ArrayList<>(List.of(src.get(0), src.get(1), c)));
            }
        }

        PriorityQueue<List<Integer>> minHeap = new PriorityQueue<>((a, b) -> a.get(2) - b.get(2));  // [point, c]
        minHeap.offer(new ArrayList<>(List.of(points[0][0], points[0][1], 0)));
        Set<List<Integer>> visited = new HashSet<>();

        while (!minHeap.isEmpty()) {
            List<Integer> cur = minHeap.poll();
            int x1 = cur.get(0), y1 = cur.get(1), c1 = cur.get(2);
            List<Integer> src = new ArrayList<>(List.of(x1, y1));
            if (visited.contains(src)) {
                continue;
            }
            visited.add(src);
            totalC += c1;

            // add neighbours to minheap
            for (List<Integer> neigh : adj.get(src)) {
                // int x2 = neigh.get(0), y2 = neigh.get(1), c2 = neigh.get(2);
                minHeap.add(neigh);
            }
        }
        return totalC;
    }
}

public class Point {
    int x;
    int y;
    int c;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public Point(int x, int y, int c) {
        this.x = x;
        this.y = y;
        this.c = c;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        Point other = (Point) obj;
        if (this.x == other.x && this.y == other.y) {
            return true;
        }
        else {
            return false;
        }
    }
    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }
}
