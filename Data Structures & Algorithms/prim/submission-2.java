// Time taken: 22:52
class Solution {
    public int minimumSpanningTree(List<List<Integer>> edges, int n) {
        int totalW = 0;
        // build adj list
        Map<Integer, List<int[]>> adj = new HashMap<>();    // src -> [dest, w]
        for (int i = 0; i < n; i++) {
            // initalize all nodes.
            adj.put(i, new ArrayList<>());
        }
        for (List<Integer> edge : edges) {
            int src = edge.get(0), dest = edge.get(1), w = edge.get(2);
            adj.get(src).add(new int[]{dest, w});
            adj.get(dest).add(new int[]{src, w});
        }

        // compute MST
        PriorityQueue<int[]> minHeap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));  // [w, node]
        minHeap.offer(new int[]{0, 0});
        Set<Integer> visited = new HashSet<>();
        
        while (!minHeap.isEmpty()) {
            int[] cur = minHeap.poll();
            int w1 = cur[0], src = cur[1];
            if (visited.contains(src)) {
                continue;
            }
            visited.add(src);
            totalW += w1;

            // add neighbours to minheap
            for (int[] neigh : adj.get(src)) {
                if (visited.contains(neigh[0])) {
                    continue;
                }
                minHeap.add(new int[]{neigh[1], neigh[0]});
            }
        }
        if (visited.size() != n) {
            return -1;
        }
        return totalW;

    }
}    
