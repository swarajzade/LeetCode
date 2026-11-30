
class Solution {
    public int divide(int dividend, int divisor) {

        // Handle overflow case
        if (dividend == Integer.MIN_VALUE && divisor == -1) {
            return Integer.MAX_VALUE;
        }

        // Check whether result is positive or negative
        boolean negative = (dividend < 0) ^ (divisor < 0);

        // Convert to long to handle Integer.MIN_VALUE
        long a = Math.abs((long) dividend);
        long b = Math.abs((long) divisor);

        long ans = 0;

        // Bit manipulation
        while (a >= b) {
            long temp = b;
            long multiple = 1;

            while (a >= (temp << 1)) {
                temp = temp << 1;
                multiple = multiple << 1;
            }

            a = a - temp;
            ans = ans + multiple;
        }

        if (negative) {
            ans = -ans;
        }

        return (int) ans;
    }
}
