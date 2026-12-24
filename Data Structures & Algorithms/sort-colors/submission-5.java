class Solution {
    public void sortColors(int[] nums) {
        int zero = 0, two = nums.length - 1, i = 0;

        while (i <= two) {
            if (nums[i] == 0) {
                swap(nums, zero, i);
                zero++;
            } else if (nums[i] == 2) {
                swap(nums, two, i);
                two--;
                i--;
            } i++;
        }
    }

    public void swap(int[] nums, int i, int j) {
            int temp = nums[i];
            nums[i] = nums[j];
            nums[j] = temp;
        }
}