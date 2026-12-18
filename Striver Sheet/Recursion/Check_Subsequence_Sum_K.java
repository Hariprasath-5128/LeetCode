class Solution {
    public boolean checkSubsequenceSum(int[] nums, int k) {
        return check(nums, 0, k, 0);
    }

    public boolean check(int[] nums, int sum, int k, int index) {
        if (index == nums.length) {
            if (sum == k) {
                return true;
            }
            return false;
        }

        // Pick
        sum += nums[index];

        if (check(nums, sum, k, index + 1) == true) {
            return true;
        }

        // Backtrack
        sum -= nums[index];

        // Not Pick
        if (check(nums, sum, k, index + 1) == true) {
            return true;
        }

        return false;
    }
}
