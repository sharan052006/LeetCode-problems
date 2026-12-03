class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int rows = matrix.length;
        int cols = matrix[0].length;
        int right = rows * cols - 1;
        int left = 0;
        while (left <= right) {
            int mid = left + (right - left) / 2;
            int i = mid / cols;
            int j = mid % cols;
            if (matrix[i][j] < target) {
                left = mid + 1;
            } else if (matrix[i][j] > target) {
                right = mid - 1;
            } else {
                return true;
            }
        }
        return false;
    }

}