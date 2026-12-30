class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int[][] cache = new int[nums.length][totalSum * 2 + 1];
        for (int i = 0; i < cache.length; i++) {
            for (int j = 0; j < cache[i].length; j++) {
                cache[i][j] = -1;
            }
        }
        return dfs(nums, target, 0, 0, cache, totalSum);
    }

    public int dfs(int[] nums, int target, int curSum, int i, int[][] cache, int offset) {
        if (i == nums.length) {
            return target == curSum ? 1 : 0;
        }
        if (cache[i][curSum + offset] != -1) {
            return cache[i][curSum + offset];
        }

        // add number
        int add = dfs(nums, target, curSum + nums[i], i + 1, cache, offset);

        // subtract number
        int sub = dfs(nums, target, curSum - nums[i], i + 1, cache, offset);

        // compute # of ways to sum to target.
        cache[i][curSum + offset] = add + sub;
        return cache[i][curSum + offset];
    }
}
