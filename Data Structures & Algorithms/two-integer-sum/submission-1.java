class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i = 0;
        int j = 0;
        for (; i < nums.length - 1; i++) {
            for (j = i + 1; j <= nums.length - 1; j++) {
                if (nums[i] + nums[j] == target) {
                    break;
                }
            }
            if (nums[i] + nums[j] == target) {
                break;
            }
        }
        return new int[]{i,j};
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
