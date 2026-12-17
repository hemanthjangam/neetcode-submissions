class Solution {
    public int majorityElement(int[] nums) {
        if (nums.length == 1 || nums.length == 2) return nums[0];
        Integer candidate = null;
        int count = 0;
        for (int num : nums) {
            if (candidate == null || count <= 0) {
                candidate = num;
                count++;
            } else if (num == candidate) count++;
            else count--;
        }

        return candidate;
    }
}