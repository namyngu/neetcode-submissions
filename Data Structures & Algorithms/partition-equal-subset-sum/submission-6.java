// same as solution 1 but more efficient cache.

class Solution {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }
        if (totalSum % 2 != 0) {
            return false;
        }

        int target = totalSum / 2;
        int[][] cache = new int[nums.length][target];        // -1: not visited, 1: true, 0: false
        for (int i = 0; i < cache.length; i++) {
            for (int j = 0; j < cache[i].length; j++) {
                cache[i][j] = -1;
            }
        }

        return dfs(nums, 0, target, 0, cache);

        
    }

    public boolean dfs(int[] nums, int i, int target, int curSum, int[][] cache) {
        if (i >= nums.length || curSum > target) {
            return false;
        }
        if (cache[i][curSum] != -1) {
            return cache[i][curSum] == 1 ? true : false;
        }

        // skip current num
        if (dfs(nums, i + 1, target, curSum, cache)) {
            return true;
        } 

        // use current num
        if (curSum + nums[i] == target) {
            return true;
        }

        if (dfs(nums, i + 1, target, curSum + nums[i], cache)) {
            return true;
        }

        cache[i][curSum] = 0;
        return false;
    }
}