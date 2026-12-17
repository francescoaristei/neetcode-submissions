class Solution {
    private int partition(int r, int p, int[] nums) {
        int x = nums[p];
        int j = r;
        int i = j - 1;
        while (j < p) {
            if (nums[j] < x) {
                int temp = nums[++i];
                nums[i] = nums[j];
                nums[j] = temp;
            }
            j++;
        }
        nums[p] = nums[i + 1];
        nums[i + 1] = x;
        return i + 1;
    }

    private void quickSort(int r, int p, int[] nums) {
        if (r < p) {
            int q = partition(r, p, nums);
            quickSort(r, q - 1, nums);
            quickSort(q + 1, p, nums);
        }
    }

    public void sortColors(int[] nums) {
        quickSort(0, nums.length - 1, nums);
    }
}