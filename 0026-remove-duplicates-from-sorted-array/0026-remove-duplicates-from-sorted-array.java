class Solution {
    public int removeDuplicates(int[] nums) {
      if (nums == null || nums.length == 0) {
            return 0;
        }

        // Pointer slow tracks the boundary of unique elements
        int slow = 0;

        // Pointer fast scans the array to discover new unique elements
        for (int fast = 1; fast < nums.length; fast++) {
            // Found a new distinct element
            if (nums[fast] != nums[slow]) {
                slow++;
                nums[slow] = nums[fast]; // Shift unique element to the front
            }
        }

        // Total count of unique elements is index + 1
        return slow + 1;
    }
}