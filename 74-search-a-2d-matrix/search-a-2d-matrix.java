
class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {

        int m = matrix.length;
        int n = matrix[0].length;

        int f = 0;
        int b = m * n - 1;

        while (f <= b) {

            int mid = f + (b - f) / 2;

            int row = mid / n;
            int col = mid % n;

            if (matrix[row][col] == target) {
                return true;
            }
            else if (matrix[row][col] < target) {
                f = mid + 1;
            }
            else {
                b = mid - 1;
            }
        }

        return false;
    }
}