class Solution {
    public void sortColors(int[] nums) {
        int[] c = new int[3];
        int[] b = new int[nums.length + 1];

        // c[i] = elements of nums equal to nums[i]
        for(int i = 0; i < nums.length; i++) {
            c[nums[i]] += 1;
        }

        // c[i] = elements of nums <= to nums[i]
        for (int i = 1; i < c.length; i++) {
            c[i] += c[i - 1];
        }

        for (int i = 0; i < c.length; i++) {
            System.out.println(c[i]);
        }

        System.out.println("-----");

        for (int i = nums.length - 1; i >= 0; i--) {
            b[c[nums[i]]] = nums[i];
            c[nums[i]] -= 1; 
        }

        for (int i = 0; i < b.length; i++) {
            System.out.println(b[i]);
        }

        // modify in place
        for (int i = b.length - 1; i > 0; i--) {
            nums[i - 1] = b[i];
        }
    }
}