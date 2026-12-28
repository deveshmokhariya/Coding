class Solution {
    public int longestAlternatingSubarray(int[] nums, int threshold) {
        int n = nums.length;
        int res = 0;
        int curr = 0;

        for (int i = 0; i < n; i++) {
            if (nums[i] > threshold) {
                curr = 0;
            } else if (curr > 0 && (nums[i] % 2 != nums[i - 1] % 2)) {
                curr++;
            } else {
                curr = (nums[i] % 2 == 0) ? 1 : 0;
            }
            res = Math.max(res, curr);
        }

        return res;
    }
}