class Solution {
    public int[] twoSum(int[] nums, int target) {
        Arrays.sort(nums);
        int i = 0;
        int j = nums.length - 1;
        while (nums[i] + nums[j] != target) {
            if (nums[i] + nums[j] > target) {
                j = j - 1;
            } else if (nums[i] + nums[j] < target) {
                i = i + 1;
            }
        }
        return new int[]{i, j};
    }
}
