class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long sumMax = 0L;
        long sumMin = 0L;
        int[] stack = new int[n];
        int top;
        top = -1;
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MIN_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] >= curr) {
                int mid = stack[top--];
                int left = (top < 0) ? -1 : stack[top];
                long count = (long) (mid - left) * (i - mid);
                sumMin += count * nums[mid];
            }
            stack[++top] = i;
        }
        top = -1;
        for (int i = 0; i <= n; i++) {
            int curr = (i == n) ? Integer.MAX_VALUE : nums[i];
            while (top >= 0 && nums[stack[top]] <= curr) {
                int mid = stack[top--];
                int left = (top < 0) ? -1 : stack[top];
                long count = (long) (mid - left) * (i - mid);
                sumMax += count * nums[mid];
            }
            stack[++top] = i;
        }
        return sumMax - sumMin;
    }
}