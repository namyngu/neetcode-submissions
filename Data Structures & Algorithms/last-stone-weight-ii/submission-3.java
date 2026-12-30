class Solution {
    public int lastStoneWeightII(int[] stones) {
        int totalSum = 0;
        for (int stone : stones) {
            totalSum += stone;
        }
        int target = totalSum / 2;
        
        int[][] cache = new int[stones.length][totalSum];       // we cache the current sum
        for (int[] arr : cache) {
            Arrays.fill(arr, -1);
        }
        int other = (int) Math.ceil(totalSum / 2.0);
        int ans = Math.abs(totalSum - dfs(stones, 0, 0, target, cache) * 2);

        // debugging
        // for (int i = 0; i < cache.length; i++) {
        //     for (int j = 0; j < cache[i].length; j++) {
        //         System.out.println("i = " + i + " | " + "sum = " + j + " | " + "cache[i][sum] = " + cache[i][j]);
        //     }
            
        // }

        return ans;
    }

    public int dfs(int[] stones, int i, int curSum, int target, int[][] cache) {
        if (i == stones.length) {
            return curSum;
        }
        // if (curSum == target) {
        //     cache[i][curSum] = 0;
        //     return 0;
        // }
        if (cache[i][curSum] != -1) {
            return cache[i][curSum];
        }

        // skip stone
        int skip = dfs(stones, i + 1, curSum, target, cache);

        // include stone
        int include = dfs(stones, i + 1, curSum + stones[i], target, cache);


        if (Math.abs(skip - target) <= Math.abs(include - target)) {
            cache[i][curSum] = skip;
        }   
        else {
            cache[i][curSum] = include;
        }
        
        return cache[i][curSum];
    }
}