class Solution {
    public int[] sortArray(int[] nums) {
        sort(nums, 0, nums.length - 1);
        return nums;
    }

    public void sort(int[] nums, int low, int high) {
        if (low >= high) return;

        int mid = low + (high - low) / 2;
        sort(nums, low, mid);
        sort (nums, mid + 1, high);
        merge (nums, low, mid, high);
    }

    public void merge(int[] nums, int low, int mid, int high) {
        ArrayList<Integer> temp = new ArrayList<>();
        int i = low, j = mid + 1;

        while (i <= mid && j <= high) {
            if (nums[i] <= nums[j]) {
                temp.add(nums[i]); i++;
            } else {
                temp.add(nums[j]); j++;
            }
        }

        while (i <= mid) {
            temp.add(nums[i]); i++;
        }

        while (j <= high) {
            temp.add(nums[j]); j++;
        }

        for (i = low; i <= high; i++) {
            nums[i] = temp.get(i - low);
        }
    }
}