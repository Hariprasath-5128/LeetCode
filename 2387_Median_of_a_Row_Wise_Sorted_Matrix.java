import java.util.*;

class Solution {
    // Upper Bound tells you the number of elements that are less than or equal to the given value.
    public int sumUpperBound(int value, int[][] matrix) {
        int count = 0;
        int n = matrix.length;
        int m = matrix[0].length;

        for (int i = 0; i < n; i++) {
            int low = 0;
            int high = m;

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (matrix[i][mid] > value)
                    high = mid;
                else
                    low = mid + 1;
            }

            count += low;
        }

        return count;
    }

    public int findMedian(int[][] matrix) {
        int low = Integer.MAX_VALUE;
        int high = Integer.MIN_VALUE;
        int n = matrix.length;
        int m = matrix[0].length;
        int tar_ind = ((n * m) / 2) + 1;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (low > matrix[i][j])
                    low = matrix[i][j];

                if (high < matrix[i][j])
                    high = matrix[i][j];
            }
        }

        while (low < high) {
            int mid = low + (high - low) / 2;
            int count = sumUpperBound(mid, matrix);

            if (count < tar_ind)
                low = mid + 1;
            else
                high = mid;
        }

        return low;
    }
}
