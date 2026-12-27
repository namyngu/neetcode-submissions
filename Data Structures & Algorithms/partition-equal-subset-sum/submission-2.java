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
        Set<Pair> cache = new HashSet<>();        // item,sum -> true/false

        return dfs(nums, 0, target, 0, cache);

        
    }

    public boolean dfs(int[] nums, int i, int target, int curSum, Set<Pair> cache) {
        if (i >= nums.length) {
            return false;
        }
        if (cache.contains(new Pair(i, curSum))) {
            return false;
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

        cache.add(new Pair(i, curSum));
        return false;
    }
}

class Pair {
    int sum;
    int i;

    public Pair(int i, int sum) {
        this.i = i;
        this.sum = sum;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        Pair newObj = (Pair) obj;
        if (this.sum == newObj.sum && this.i == newObj.i) {
            return true;
        }
        else {
            return false;
        }
    }

    @Override
    public int hashCode() {
        return Objects.hash(i, sum);
    }
}
