
class Solution {
    public int mySqrt(int x) {
        int low = 0;
        int high = x;
        int ans = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            // Check using division to avoid overflow
            if (mid == 0 || mid <= x / mid) {
                ans = mid;
                low = mid + 1;
            } else if (mid == 0) {
                return 0;
            } else {
                high = mid - 1;
            }
        }

        return ans;
    }
}
