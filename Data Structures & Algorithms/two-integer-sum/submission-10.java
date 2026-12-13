class Solution {
    public int[] twoSum(int[] nums, int target) {
        int i;
        Map<Integer, Integer> hm = new HashMap<>();
        for(i = 0; i < nums.length; i++) {
            hm.put(nums[i], i);
        }
        for(i = 0; i < nums.length; i++) {
            int diff = target-nums[i];
            if ((hm.containsKey(diff)) && hm.get(diff) != i) {
                return new int[]{i, hm.get(diff)};
            }
        }
        return new int[]{0,0};
    }
}
