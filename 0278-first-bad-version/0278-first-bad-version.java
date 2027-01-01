public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        return helper(1, n);
    }

    private int helper(int lo, int hi) {
        if (lo == hi) {
            return lo;
        }
        int mid = lo + (hi - lo) / 2;
        if (isBadVersion(mid)) {
            return helper(lo, mid);
        }
        return helper(mid + 1, hi);
    }
}