class Solution {
    public int nthUglyNumber(int n, int a, int b, int c) {
        int low = 1;
        int high = 2_000_000_000;

        int ab = lcm(a, b, high);
        int bc = lcm(b, c, high);
        int ac = lcm(a, c, high);
        int abc = lcm(ab, c, high);

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = countUglyUpTo(mid, a, b, c, ab, bc, ac, abc);

            if (count >= n) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        return low;
    }
    private int countUglyUpTo(
            int x, int a, int b, int c,
            int ab, int bc, int ac, int abc) {
        return (x / a) + (x / b) + (x / c)
                - (x / ab) - (x / bc) - (x / ac)
                + (x / abc);
    }
    private int gcd(int x, int y) {
        while (y != 0) {
            int temp = x % y;
            x = y;
            y = temp;
        }
        return x;
    }
    private int lcm(int x, int y, int cap) {
        if (x > cap || y > cap) {
            return cap;
        }
        int g = gcd(x, y);
        int quotient = x / g;
        if (quotient > cap / y) {
            return cap;
        }
        return quotient * y;
    }
}