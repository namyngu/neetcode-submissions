// Time taken: ~40mins
class Solution {
    public double maxProbability(int n, int[][] edges, double[] succProb, int start_node, int end_node) {
        double res = 1;
        //build adj list
        Map<Integer, List<Node>> adj = new HashMap<>();     // node -> List<Node> neighbours
        for (int i = 0; i < n; i++) {
            // initialize every node
            adj.put(i, new ArrayList<>());
        }
        for (int i = 0; i < edges.length; i++) {
            Node src = new Node(edges[i][0], succProb[i]);
            Node dest = new Node(edges[i][1], succProb[i]);

            adj.get(src.val).add(dest);
            adj.get(dest.val).add(src);
        }

        PriorityQueue<Node> maxHeap = new PriorityQueue<>((a ,b) -> Double.compare(b.p, a.p));
        Set<Integer> visited = new HashSet<>();
        maxHeap.offer(new Node(start_node, 1));
        while (!maxHeap.isEmpty()) {
            Node cur = maxHeap.poll();
            if (cur.val == end_node) {
                return cur.p;
            }
            if (visited.contains(cur.val)) {
                continue;
            }
            visited.add(cur.val);

            // add neighbours to maxheap
            for (Node neigh : adj.get(cur.val)) {
                neigh.p = neigh.p * cur.p;
                maxHeap.add(neigh);
            }
        }
        return 0;
    }
}

class Node {
    int val;
    double p;
    
    public Node(int val) {
        this.val = val;
    }
    public Node(int val, double p) {
        this.val = val;
        this.p = p;
    }
}