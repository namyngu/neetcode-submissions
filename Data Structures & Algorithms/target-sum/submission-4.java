// DFS with cache
class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sumTotal = 0;
        for (int num : nums) {
            sumTotal += num;
        }
        Map<String, Integer> cache = new HashMap<>();   // i,curSum -> count
        int res = dfs(nums, target, 0, 0, cache);
        return res;
    }

    // preorder dfs
    public int dfs(int[] nums, int target, int i, int curSum, Map<String, Integer> cache) {
        if (cache.containsKey(i + "," + curSum)) {
            return cache.get(i + "," + curSum);
        }
        if (i >= nums.length) {
            if (curSum == target) {
                return 1;
            }
            else {
                return 0;
            }
        }

        int ans = 0;
        // subtract
        ans += dfs(nums, target, i + 1, curSum - nums[i], cache);
        // addition
        ans += dfs(nums, target, i + 1, curSum + nums[i], cache);

        cache.put(i + "," + curSum, ans);
        return ans;
    }
}
