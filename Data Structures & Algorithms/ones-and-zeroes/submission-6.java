class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        List<int[]> input = new ArrayList<>();
        for (String str : strs) {
            int zero = 0;
            int one = 0;
            for (int i = 0; i < str.length(); i++) {
                if (str.charAt(i) == '0') {
                    zero++;
                }
                else {
                    one++;
                }
            }
            input.add(new int[]{zero, one});
        }

        // cache max # of additional subsets (strings) you can select from current position.
        int[][][] cache = new int[input.size()][m + 1][n + 1];         // [i][m][n]
        for (int i = 0; i < cache.length; i++) {
            for (int j = 0; j < cache[i].length; j++) {
                for (int k = 0; k < cache[i][j].length; k++) {
                    cache[i][j][k] = -1;
                }
            }
        }

        return dfs(input, 0, m, n, 0, 0, new ArrayList<>(), cache);
    }

    public int dfs(List<int[]> input, int i, int m, int n, int countM, int countN, List<int[]> curSubsets, int[][][] cache) {
        if (i == input.size()) {
            return 0;
        }
        if (cache[i][countM][countN] != -1) {
            return cache[i][countM][countN];
        }

        // skip subset
        int skip = dfs(input, i + 1, m, n, countM, countN, curSubsets, cache);

        // include subset
        int[] cur = input.get(i);
        int include = -1;
        if (cur[0] + countM <= m && cur[1] + countN <= n) {
            curSubsets.add(cur);
            include = 1 + dfs(input, i + 1, m, n, countM + cur[0], countN + cur[1], curSubsets, cache);
            curSubsets.remove(curSubsets.size() - 1);
        }
        
        cache[i][countM][countN] = Math.max(skip, include);
        return cache[i][countM][countN];
    }
}