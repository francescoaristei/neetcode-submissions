class Solution {
    public int search(int[] nums, int target) {
        // find the pivot
        int n = nums.length - 1;
        int l = 0;
        int r = n;
        int pivot = -1;

        while (l < r) {
            int mid = l + (r - l) / 2;

            if (nums[mid] < nums[n]) {
                r = mid;
            } else {
                l = mid + 1;
            }
        }

        pivot = l;

        // apply binary search on the correct half
        if (nums[n] < target) {
            l = 0;
            r = pivot - 1;
        } else {
            l = pivot;
            r = n;
        }

        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (nums[mid] == target) {
                return mid;
            }
            if (nums[mid] > target) {
                r = mid - 1;
            } else {
                l = mid + 1;
            }
        }
        return -1;
    }
}
