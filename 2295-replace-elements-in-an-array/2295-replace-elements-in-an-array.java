class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int maxVal = 1_000_000;
        int[] indexOf = new int[maxVal + 1];

        for (int i = 0; i < nums.length; i++) {
            indexOf[nums[i]] = i;
        }

        for (int i = 0; i < operations.length; i++) {
            int oldVal = operations[i][0];
            int newVal = operations[i][1];

            int idx = indexOf[oldVal];
            nums[idx] = newVal;
            indexOf[newVal] = idx;
        }

        return nums;
    }
}