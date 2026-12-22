package array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// Assignments
// 1. https://leetcode.com/problems/build-array-from-permutation/submissions/2221725083/

// 2. https://leetcode.com/problems/concatenation-of-array/submissions/2221732811/

// 3. https://leetcode.com/problems/running-sum-of-1d-array/submissions/2221736235/

// 4. https://leetcode.com/problems/richest-customer-wealth/submissions/2221744005/

// 5. https://leetcode.com/problems/shuffle-the-array/submissions/2221771540/

// 6. https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/submissions/2221779351/
// 7. https://leetcode.com/problems/number-of-good-pairs/submissions/2221793634/
// 8. https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/submissions/2221802929/
// 14. https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/submissions/2221837033/
// 15. https://leetcode.com/problems/matrix-diagonal-sum/submissions/2221848999/
// 19. https://leetcode.com/problems/maximum-population-year/submissions/2221893467/
// 24. https://leetcode.com/problems/maximum-subarray/submissions/2222018327/
// 25. https://leetcode.com/problems/reshape-the-matrix/submissions/2222043486/
// 27. https://leetcode.com/problems/remove-duplicates-from-sorted-array/submissions/2222077919/
// 28. https://leetcode.com/problems/minimum-cost-to-move-chips-to-the-same-position/submissions/2222091413/

// Medium
// 1. https://leetcode.com/problems/spiral-matrix/submissions/2222136583/
// 2. https://leetcode.com/problems/spiral-matrix-ii/submissions/2222326368/

public class Array {

    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6 };
        // System.out.println(Arrays.toString(swapIndexElement(arr, 1, 4)));

        // System.out.println(maxInArray(arr));
        // System.out.println(Arrays.toString(reverseArray(arr)));

        // int [] nums = {2,3,5,1,3};
        // kidsWithCandies(nums, 3);
        // shuffle(arr, 3);

        // int[] nums = new int[] { -2, 1, -3, 4, -1, 2, 1, -5, 4 };
        // numIdenticalPairs(nums);
        // smallerNumbersThanCurrent(nums);
        // int mat[][] = {{1,2,3},{4,5,6},{7,8,9}};
        //
        // int[][] logs = new int[][] { { 1950, 1961 }, { 1960, 1971 }, { 1970, 1981 }
        // };
        // maximumPopulation(logs);

        // maxSubArray(nums);
        // 
        // int[][] matrix = new int[][]{{1, 2, 3}, {4, 5, 6}, {7,8,9}, {10, 11, 12}};
        // spiralOrder(matrix);
        generateMatrix(5);
    }

    private static int[] reverseArray(int[] arr) {
        int[] reverse = new int[arr.length];
        for (int i = 0; i < reverse.length; i++) {

            reverse[i] = arr[arr.length - i - 1];

        }

        return reverse;
    }

    private static int maxInArray(int[] arr) {
        int max = arr[0];

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }

        }

        return max;
    }

    private static int[] swapIndexElement(int[] arr, int i, int j) {
        int temp = arr[j];
        arr[j] = arr[i];
        arr[i] = temp;

        return arr;
    }

    // int [] arr = {1, 2, 3, 4, 5,6};

    public static int[] shuffle(int[] nums, int n) {
        int length = nums.length;
        int newArray[] = new int[length];
        int index = 0;

        for (int i = 0; i < n; i++) {
            newArray[index] = nums[i];
            newArray[index + 1] = nums[n + i];

            index += 2;

        }
        return newArray;

    }

    public static List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        List<Boolean> maxCandies = new ArrayList<>();

        int max = maxInArray(candies);

        for (int i = 0; i < candies.length; i++) {
            if (candies[i] + extraCandies >= max) {
                maxCandies.add(true);

            } else {
                maxCandies.add(false);
            }

        }

        System.out.println(maxCandies);

        return maxCandies;

    }

    public static int numIdenticalPairs(int[] nums) {
        int count = 0;

        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {

                if (nums[i] == nums[j]) {
                    count++;
                }

            }

        }

        System.out.println(count);

        return count;

    }

    public static int[] smallerNumbersThanCurrent(int[] nums) {
        int result[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            int count = 0;

            for (int j = 0; j < nums.length; j++) {
                if (nums[i] > nums[j] && i != j) {
                    count++;
                }

            }
            result[i] = count;

        }
        System.out.println(Arrays.toString(result));

        return result;

    }

    // int m = 2;
    // int n = 2;
    // int[][] indices = new int[][]{{1, 1}, {0, 0}};

    public static int oddCells(int m, int n, int[][] indices) {
        int count = 0;

        int[][] newMatrix = new int[m][n];

        for (int i = 0; i < indices.length; i++) {
            int row = indices[i][0];
            int col = indices[i][1];

            newMatrix = incrementMatrix(newMatrix, row, col, m, n);
        }

        for (int[] row : newMatrix) {
            for (int i = 0; i < row.length; i++) {
                if (row[i] % 2 != 0) {
                    count++;
                }

            }

        }

        return count;

    }

    private static int[][] incrementMatrix(int[][] newMatrix, int row, int col, int m, int n) {

        // Row increment
        for (int i = 0; i < n; i++) {
            newMatrix[row][i]++;
        }

        // Col Increment
        for (int i = 0; i < m; i++) {
            newMatrix[i][col]++;
        }

        return newMatrix;
    }

    public static int diagonalSum(int[][] mat) {
        int length = mat.length;
        int sum = 0;
        int reverseDiagonalSum = length - 1;

        for (int i = 0; i < length; i++) {
            for (int j = 0; j < mat[0].length; j++) {

                if (i == j || i + j == reverseDiagonalSum) {
                    sum += mat[i][j];
                }

            }

        }

        System.out.println(sum);

        return sum;

    }

    public static int maximumPopulation(int[][] logs) {
        int maxPop = 0;
        int maxYearIndex = 0;
        int maxPopYear = 1950;

        int[] popCount = new int[101];

        for (int[] person : logs) {
            int birthYear = person[0];
            int deadthYear = person[1];

            popCount = countPopulation(popCount, birthYear, deadthYear);

        }

        for (int i = 0; i < popCount.length; i++) {
            if (popCount[i] > maxPop) {
                maxPop = popCount[i];
                maxYearIndex = i;
            }

        }

        maxPopYear += maxYearIndex;

        System.out.println(maxPopYear);

        return maxPopYear;

    }

    private static int[] countPopulation(int[] popCount, int birthYear, int deadthYear) {

        int age = deadthYear - birthYear;
        int startIndex = birthYear - 1950;

        for (int i = 0; i < age; i++) {
            popCount[startIndex]++;
            startIndex++;
        }

        return popCount;
    }

    public static int maxSubArray(int[] nums) {
        int current = nums[0];
        int max = current;

        for (int i = 1; i < nums.length; i++) {
            if (current + nums[i] < nums[i]) {
                current = nums[i];

            } else {
                current += nums[i];
            }
            max = Math.max(current, max);

        }

        System.out.println(max);

        return max;

    }

        public static  int[][] matrixReshape(int[][] mat, int r, int c) {
            int row = mat.length;
            int col = mat[0].length;

            if ((row==r && col==c) || row*col != r*c) {
                for (int[] value : mat) {
                System.out.println(Arrays.toString(value));
                
            }
                return mat;
            }

            int newMat[][] = new int[r][c];
            int [] helper = new int[row*col];
            int index=0;
            for (int[] arr : mat) {
                for (int i = 0; i < arr.length; i++) {
                    helper[index++]=arr[i];
                }
                
            }

            index=0;
            for (int i = 0; i <r; i++) {
                for (int j = 0; j <c; j++) {
                    newMat[i][j]=helper[index++];
                }
                
            }
            
            for (int[] value : newMat) {
                System.out.println(Arrays.toString(value));
                
            }
            return newMat;
    }

    // int[] nums = new int[]{0, 0, 1, 1, 1, 2, 2, 3, 3, 4};
        public static  int removeDuplicates(int[] nums) {
            int lastInserted = nums[0];
            int distinct = 1;
            for (int i = 1; i < nums.length; i++) {
                if (lastInserted<nums[i]) {
                    lastInserted=nums[i];
                    nums[distinct++]=nums[i];
                }   
            }
            System.out.println(distinct);
            return distinct;
        
    }

        public static  int minCostToMoveChips(int[] position) {
            int countEven = 0;
            int countOdd = 0;

            for (int i = 0; i < position.length; i++) {
                if (position[i]%2==0) {
                    countEven++;
                }else{
                    countOdd++;
                }
                
            }

            return Math.min(countEven, countOdd);
        
    }

        public static  List<Integer> spiralOrder(int[][] matrix) {
            List<Integer> list = new ArrayList<>();
            int rStart = 0;
            int rEnd = matrix.length - 1;

            int cStart = 0;
            int cEnd = matrix[0].length -1;

            while (rEnd>=rStart && cEnd>=cStart) {

                // top Row
                for (int i = cStart; i <= cEnd; i++)
                    list.add(matrix[rStart][i]);
                rStart++;

                // Right Col
                for (int i = rStart; i <= rEnd; i++)
                    list.add(matrix[i][cEnd]);
                cEnd--;

                // Bottom Row

                if (rStart<=rEnd) {
                    for (int i = cEnd; i >=cStart; i--)
                        list.add(matrix[rEnd][i]);
                    rEnd--;  
                }

                // Left Col
                if (cStart<=cEnd) {
                    for (int i = rEnd; i >=rStart; i--)
                        list.add(matrix[i][cStart]);
                    cStart++;
                }  
            }

            return list; 
    }

    public static  int[][] generateMatrix(int n) {
            int rStart = 0;
            int rEnd = n - 1;

            int cStart = 0;
            int cEnd = n - 1;
            int value = 1;

            int [][] matrix = new int[n][n];


            while (rEnd>=rStart && cEnd>=cStart) {

                // top Row
                for (int i = cStart; i <= cEnd; i++)
                    matrix[rStart][i] = value++;
                rStart++;

                // Right Col
                for (int i = rStart; i <= rEnd; i++)
                    matrix[i][cEnd] = value++;
                cEnd--;

                // Bottom Row

                if (rStart<=rEnd) {
                    for (int i = cEnd; i >=cStart; i--)
                        matrix[rEnd][i]=value++;
                    rEnd--;  
                }

                // Left Col
                if (cStart<=cEnd) {
                    for (int i = rEnd; i >=rStart; i--)
                        matrix[i][cStart]=value++;
                    cStart++;
                }  
            }

            // return list; 

        return matrix;
        
    }

}
