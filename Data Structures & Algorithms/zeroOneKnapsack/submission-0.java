// Memoisation
class Solution {
    List<Integer> profit;
    List<Integer> weight;
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        this.profit = profit;
        this.weight = weight;
        int[][] cache = new int[profit.size()][capacity + 1];
        for (int i = 0; i < profit.size(); i++) {
            for (int j = 0; j < capacity + 1; j++) {
                cache[i][j] = -1;
            }
        }

        return dfs(capacity, 0, cache);
    }

    public int dfs(int cap, int item, int[][] cache) {
        if (item >= profit.size()) {
            return 0;
        }
        
        if (cache[item][cap] != -1) {
            return cache[item][cap];
        }

        // skip item
        cache[item][cap] = dfs(cap, item + 1, cache);

        // include item
        if (cap >= weight.get(item)) {
            int p = profit.get(item) + dfs(cap - weight.get(item), item + 1, cache);
            
            cache[item][cap] = Math.max(cache[item][cap], p);
        }
        return cache[item][cap];
    }
}
