class Solution {
    public int countSubsequenceWithTargetSum(int[] nums, int k) {
        return countSubsequence(0, k, 0, nums);
    }

    public int countSubsequence(int index, int k, int sum, int[] nums){
        if(index == nums.length){
            if(sum == k){
                return 1;
            }
            return 0;
        }

        sum += nums[index];
        int l = countSubsequence(index + 1, k, sum, nums);

        sum -= nums[index];
        int r = countSubsequence(index + 1, k, sum, nums);

        return l + r;
    }
}
