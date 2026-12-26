class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        int lo = matrix[0][0], hi = matrix[n - 1][n - 1];

        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;
            int count = countLE(matrix, mid);

            if (count < k) lo = mid + 1;   // need a bigger value
            else           hi = mid;       // mid is big enough (or too big)
        }
        return lo;
    }

    // Count elements <= target in O(n)
    // Start at bottom-left: move right if value <= target, else move up
    private int countLE(int[][] matrix, int target) {
        int n = matrix.length;
        int i = n - 1, j = 0, count = 0;
        while (i >= 0 && j < n) {
            if (matrix[i][j] <= target) {
                count += i + 1;   // this column's rows 0..i are all <= target
                j++;              // move right
            } else {
                i--;              // move up (value too big)
            }
        }
        return count;
    }
}
