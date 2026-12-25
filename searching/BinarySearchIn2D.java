package searching;

import java.util.Arrays;

public class BinarySearchIn2D {
    public static void main(String[] args) {
        int mat[][] = {
                { 1, 2, 3, 4 },
                { 5, 6, 7, 8 },
                { 9, 10, 11, 12 },
                { 13, 14, 15, 16 }
        };

        int indices[] = sortedMatrix(mat, 34);
        System.out.println(Arrays.toString(indices));

    }

    private static int[] sortedMatrix(int[][] mat, int target) {
        int rows = mat.length;
        int cols = mat[0].length;

        if (cols == 0) {
            return new int[] { -1, -1 };
        }

        if (cols == 1) {
            return binarySearchInCol(mat, 0, 0, rows - 1, target);
        }

        if (rows == 1) {
            return binarySearch(mat, 0, 0, cols - 1, target);
        }

        int cMid = cols / 2;

        int rEnd = rows - 1;
        int rStart = 0;

        // run the loop till 2 rows are remaining
        while (rStart < rEnd - 1) {
            int rMid = rStart + (rEnd - rStart) / 2;

            if (mat[rMid][cMid] == target) {
                return new int[] { rMid, cMid };
            }

            if (mat[rMid][cMid] > target) {
                rEnd = rMid;
            } else {
                rStart = rMid;
            }

        }

        if (mat[rStart][cMid] == target) {
            return new int[] { rStart, cMid };
        }

        if (mat[rStart + 1][cMid] == target) {
            return new int[] { rStart + 1, cMid };
        }

        // 1st Part
        if (mat[rStart][cMid - 1] >= target) {
            return binarySearch(mat, rStart, 0, cMid - 1, target);
        }

        // 2nd Part
        if (mat[rStart][cMid + 1] <= target && target >= mat[rStart][cols - 1]) {
            return binarySearch(mat, rStart, cMid + 1, cols - 1, target);
        }

        // 3rd Part
        if (mat[rStart + 1][cMid - 1] >= target) {
            return binarySearch(mat, rStart + 1, 0, cMid - 1, target);
        } else {
            return binarySearch(mat, rStart + 1, cMid + 1, cols - 1, target);
        }
    }

    private static int[] binarySearchInCol(int[][] mat, int col, int start, int end, int target) {
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mat[mid][col] == target) {
                return new int[] { mid, col };
            }

            if (mat[mid][col] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return new int[] { -1, -1 };
    }

    private static int[] binarySearch(int[][] mat, int row, int start, int end, int target) {

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (mat[row][mid] == target) {
                return new int[] { row, mid };
            }

            if (mat[row][mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return new int[] { -1, -1 };
    }

    // Row Sorted and Col Sorted
    // {{ 10, 20, 30, 40 },
    // { 15, 25, 35, 45 },
    // { 28, 29, 37, 49 },
    // { 33, 34, 38, 50 }}
    private static int[] searchIn2D(int[][] mat, int target) {
        int row = 0;
        int rowEnd = mat.length;
        int col = mat[0].length - 1;

        while (row < rowEnd && col >= 0) {
            if (mat[row][col] == target) {
                return new int[] { row, col };
            } else if (mat[row][col] > target) {
                col--;
            } else {
                row++;
            }

        }

        return new int[] { -1, -1 };

    }

}
