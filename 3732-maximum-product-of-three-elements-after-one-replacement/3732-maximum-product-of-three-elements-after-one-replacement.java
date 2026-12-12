class Solution {
    private static final long BOUND = 100_000L;

    public long maxProduct(int[] nums) {
        int max1 = Integer.MIN_VALUE;
        int max2 = Integer.MIN_VALUE;
        int max3 = Integer.MIN_VALUE;
        int min1 = Integer.MAX_VALUE;
        int min2 = Integer.MAX_VALUE;

        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];

            if (num >= max1) {
                max3 = max2;
                max2 = max1;
                max1 = num;
            } else if (num >= max2) {
                max3 = max2;
                max2 = num;
            } else if (num > max3) {
                max3 = num;
            }

            if (num <= min1) {
                min2 = min1;
                min1 = num;
            } else if (num < min2) {
                min2 = num;
            }
        }

        long lMax1 = max1;
        long lMax2 = max2;
        long lMax3 = max3;
        long lMin1 = min1;
        long lMin2 = min2;

        long best = lMax1 * lMax2 * lMax3;
        long cand1 = lMax1 * lMin1 * lMin2;
        long cand2 = lMax1 * lMax2 * BOUND;
        long cand3 = lMin1 * lMin2 * BOUND;
        long cand4 = lMax1 * lMin1 * (-BOUND);

        if (cand1 > best) best = cand1;
        if (cand2 > best) best = cand2;
        if (cand3 > best) best = cand3;
        if (cand4 > best) best = cand4;

        return best;
    }
}