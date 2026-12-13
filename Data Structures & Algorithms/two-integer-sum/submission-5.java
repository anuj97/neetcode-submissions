class Solution {
    public int[] twoSum(int[] nums, int target) {
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j <= nums.length - 1; j++) {
                if (nums[i] + nums[j] == target) {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{0,0};
    }
}

// // for asc sorted
// int i = 0;
// int j = nums.length - 1;
// while (nums[i] + nums[j] != target) {
//     if (nums[i] + nums[j] > target) {
//         j = j - 1;
//     } else if (nums[i] + nums[j] < target) {
//         i = i + 1;
//     }
// }
// return new int[]{i, j};
