// True DP solution
class Solution {
    public int maximumProfit(List<Integer> profit, List<Integer> weight, int capacity) {
        int[] cache = new int[capacity + 1];

        for (int j = 0; j < capacity + 1; j++) {
            int w = weight.get(0);
            cache[j] = (j >= w) ? profit.get(0) : 0;
        }

        // edge case only 1 item
        if (profit.size() == 1) {
            return cache[capacity];
        }

        int i = 1;
        while (i < profit.size()) {
            int[] cur = new int[capacity + 1];
            for (int j = 0; j < cur.length; j++) {
                // skip item
                cur[j] = cache[j];

                // include item
                int newCap = j - weight.get(i);
                if (newCap >= 0) {
                    int p = profit.get(i) + cache[newCap];
                    cur[j] = Math.max(cur[j], p);
                }
            }
            cache = cur;
            i++;
        }

        return cache[capacity];
    }
}
