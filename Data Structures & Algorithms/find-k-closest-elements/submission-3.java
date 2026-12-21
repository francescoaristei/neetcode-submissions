class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int l = 0;
        int r = k - 1;
        while (r < arr.length) {
            if (r + 1 < arr.length) {
                int ldiff = Math.abs(arr[l] - x);
                int rdiff = Math.abs(arr[r + 1] - x);
                if (ldiff > rdiff) {
                    l++;
                    r++;
                    continue;
                } else if (ldiff == rdiff) {
                    if (arr[l] < arr[r + 1])  break;
                    l++;
                    r++;
                    continue;
                } 
            }
            break;
        }
        List<Integer> res = new ArrayList<>();
        for (int i = l; i <= r; i ++) {
            res.add(arr[i]);
        }
        return res;
    }
}