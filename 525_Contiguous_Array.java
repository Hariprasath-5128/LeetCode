import java.util.HashMap;

class Solution {
    public int findMaxLength(int[] nums) {
        int sum = 0;
        int maxLen = 0;

        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0, -1);

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                sum--;
            } else {
                sum++;
            }

            // A repeated prefix sum means the enclosed subarray has equal 0s and 1s.
            if (map.containsKey(sum)) {
                int len = i - map.get(sum);
                maxLen = Math.max(len, maxLen);
            } else {
                // Keep the first occurrence to maximize subarray length.
                map.put(sum, i);
            }
        }

        return maxLen;
    }
}
