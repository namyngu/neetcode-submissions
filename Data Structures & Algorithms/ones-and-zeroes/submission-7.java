class Solution {
    int m;
    int n;
    public int findMaxForm(String[] strs, int m, int n) {
        List<int[]> input = new ArrayList<>();      // [zero_count, one_count]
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
            if (zero <= m && one <= n) {
                input.add(new int[]{zero, one});
            }
        }

        this.m = m;
        this.n = n;
        // cache max # of additional subsets (strings) you can select from current position.
        int[][][] cache = new int[input.size()][m + 1][n + 1];       // [i, m, n]
        for (int i = 0; i < cache.length; i++) {
            for (int j = 0; j < cache[i].length; j++) {
                for (int k = 0; k < cache[i][j].length; k++) {
                    cache[i][j][k] = -1;
                }
            }
        }
        return dfs(input, 0, 0, 0, cache);
    }

    // return no. of strs in subset
    public int dfs(List<int[]> input, int i, int countM, int countN, int[][][] cache) {
        if (i >= input.size()) {
            return 0;
        }
        if (countM > m || countN > n) {
            return 0;
        }
        if (cache[i][countM][countN] != -1) {
            return cache[i][countM][countN];
        } 
        
        int[] arr = input.get(i);
        // skip string
        int skip = dfs(input, i + 1, countM, countN, cache);

        // include string
        int include = 0;
        if (countM + arr[0] <= m && countN + arr[1] <= n) {
            include = 1 + dfs(input, i + 1, countM + arr[0], countN + arr[1], cache);
        }

        cache[i][countM][countN] = Math.max(skip, include);
        return cache[i][countM][countN];
    }
}