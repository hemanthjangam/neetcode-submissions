class Solution {
    public int[] getConcatenation(int[] nums) {
        int i = nums.length, j = nums.length * 2;
        int[] result = new int[j];
        for (int curr = 0; curr < nums.length; curr++) {
            result[curr] = nums[curr];
            result[i++] = nums[curr];
        }
        return result;
    }
}