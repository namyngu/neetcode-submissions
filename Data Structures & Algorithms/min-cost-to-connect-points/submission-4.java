class Solution {
    public int minCostConnectPoints(int[][] points) {
        // build adj list
        Map<Point, List<Point>> adj = new HashMap<>();      // src -> dest
        for (int i = 0; i < points.length; i++) {
            // initialize all points
            Point p1 = new Point(points[i][0], points[i][1]);
            adj.put(p1, new ArrayList<>());
        }
        
        for (int i = 0; i < points.length; i++) {
            for (int j = i; j < points.length; j++) {
                Point p1 = new Point(points[i][0], points[i][1]);
                Point p2 = new Point(points[j][0], points[j][1]);
                int c = Math.abs(p1.x - p2.x) + Math.abs(p1.y - p2.y);
                p1.c = c;
                p2.c = c;
                adj.get(p1).add(p2);
                adj.get(p2).add(p1);
            }
        }

        // Compute min total cost to connect all points
        int totalCost = 0;
        Queue<Point> minHeap = new PriorityQueue<>((a, b) -> a.c - b.c);
        Set<Point> visited = new HashSet<>();
        Point start = new Point(points[0][0], points[0][1], 0);
        minHeap.offer(start);
        while (visited.size() < points.length) {
            Point p1 = minHeap.poll();
            if (visited.contains(p1)) {
                continue;
            }
            visited.add(p1);
            totalCost += p1.c;

            // add neighbour points to minHeap
            for (Point p2 : adj.get(p1)) {
                minHeap.add(p2);
            }
        }
        return totalCost;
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
