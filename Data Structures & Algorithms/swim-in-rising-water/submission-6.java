// Created custom class for better readability - notice the overrided equals() and hashCode()
// Since grid is fixed size we can use boolean[][] visited instead.
class Solution {
    int res;
    public int swimInWater(int[][] grid) {
        res = 0;
        int N = grid.length;
        // Compute shortest t
        
        PriorityQueue<Node> minHeap = new PriorityQueue<>((a, b) -> a.h - b.h);
        boolean[][] visited = new boolean[N][N];
        int[][] directions = new int[][]{
            {1,0}, {-1,0}, {0,1}, {0,-1}
        };
        
        minHeap.offer(new Node(0, 0, grid[0][0]));
        while (!minHeap.isEmpty()) {
            Node cur = minHeap.poll();
            if (cur.i == N - 1 && cur.j == N - 1) {
                return Math.max(res, cur.h);
            }
            if (visited[cur.i][cur.j] == true) {
                continue;
            }
            visited[cur.i][cur.j] = true;
            res = Math.max(cur.h, res);

            // add neighbours to minheap.
            for (int[] dir : directions) {
                int r = cur.i + dir[0], c = cur.j + dir[1];
                if (r < 0 || c < 0 || r >= N || c >= N || visited[r][c]) {
                    continue;
                }
                int h = grid[r][c];
                Node neigh = new Node (r, c, h);
                minHeap.offer(neigh);
            }
        }
        return res;
    }
}

class Node {
    int i;  // row
    int j;  // column
    int h;  // height

    public Node(int i, int j) {
        this.i = i;
        this.j = j;
    }
    public Node(int i, int j, int h) {
        this.i = i;
        this.j = j;
        this.h = h;
    }
}
