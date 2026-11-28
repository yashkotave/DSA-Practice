class Solution {
    public void sortColors(int[] nums) {
       if (nums == null || nums.length <= 1) {
            return;
        }

        int count0 = 0;
        int count1 = 0;
        int count2 = 0;

        // Pass 1: Count occurrences of each number
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                count0++;
            } else if (nums[i] == 1) {
                count1++;
            } else {
                count2++;
            }
        }
        // Pass 2: Overwrite array in order 0 -> 1 -> 2
        for (int i = 0; i < count0; i++) {
            nums[i] = 0;
        }
        for (int i = count0; i < count0 + count1; i++) {
            nums[i] = 1;
        }
        for (int i = count0 + count1; i < nums.length; i++) {
            nums[i] = 2;
        }
    }
}