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
        Map<String, Boolean> cache = new HashMap<>();        // item,sum -> true/false

        return dfs(nums, 0, target, 0, cache);

        
    }

    public boolean dfs(int[] nums, int i, int target, int curSum, Map<String, Boolean> cache) {
        if (i >= nums.length || curSum > target) {
            return false;
        }
        if (cache.containsKey(i + "," + curSum)) {
            return cache.get(i + "," + curSum);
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

        cache.put(i + "," + curSum, false);
        return false;
    }
}
