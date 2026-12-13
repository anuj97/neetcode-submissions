class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i;
        int[] result = new int[2];
        Map<Integer, Integer> hm = new HashMap<>();
        for(i = 0; i < nums.length; i++) {
            hm.put(nums[i], i);
            if ((hm.get(target-nums[i]) != null) &&
                    hm.get(target-nums[i]) != i) {
                result[0] = hm.get(target-nums[i]);
                result[1] = i;
            }
        }
        return result;
    }
}
