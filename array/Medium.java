package array;

import java.util.ArrayList;
import java.util.Arrays;
// import java.util.Arrays;
import java.util.List;

// Medium
// 1. https://leetcode.com/problems/spiral-matrix/submissions/2222136583/
// 2. https://leetcode.com/problems/spiral-matrix-ii/submissions/2222326368/
// 3. https://leetcode.com/problems/spiral-matrix-iii/submissions/2222529659/
// 4. https://leetcode.com/problems/set-matrix-zeroes/submissions/2222564759/
// 5. https://leetcode.com/problems/product-of-array-except-self/submissions/2222622352/

// 7. https://leetcode.com/problems/jump-game/submissions/2222726615/
// 8. https://leetcode.com/problems/rotate-array/submissions/2222835852/
// 9. https://leetcode.com/problems/sort-colors/submissions/2222848867/
// 10. https://leetcode.com/problems/house-robber/submissions/2222884229/


public class Medium {

    public static void main(String[] args) {

        // int rows = 5;
        // int cols = 6;
        // int rStart = 1;
        // int cStart = 4;

        // spiralMatrixIII(rows, cols, rStart, cStart);
        // 
        // int[] nums = new int[]{-1, 1, 0, -3, 3};

        // productExceptSelf(nums);

            // int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7};
            // int k = 3;
            // rotate(nums,k);

            int[] nums = new int[]{2,1,1,2};
            rob(nums);


        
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

                // int rows = 5;
            // int cols = 6;
            // int rStart = 1;
            // int cStart = 4;

    public static  int[][] spiralMatrixIII(int rows, int cols, int rStart, int cStart) {

        List<int[]> list = new ArrayList<>();
        boolean[][] isVisited = new boolean[rows][cols];
        int step = 1;

        while (list.size()<rows*cols) {

            // Top Row
            for (int i = cStart; i < cStart+step; i++) {

                if (isValidCell(rStart, i, rows, cols) && !isVisited[rStart][i]) {
                    isVisited[rStart][i] = true;
                    list.add(new int[]{rStart,i});
                    
                }
                
            }
            cStart+=step;


            // Right Col
            for (int i = rStart; i < rStart+step; i++) {
                if(isValidCell(i, cStart, rows, cols) && !isVisited[i][cStart]){
                    isVisited[i][cStart] = true;
                    list.add(new int[]{i, cStart});
                }
                
            }

            rStart+=step;
            step++;

            // Bottom Row
            for (int i = cStart; i > cStart-step; i--) {
                if (isValidCell(rStart, i, rows, cols) && !isVisited[rStart][i]) {
                    isVisited[rStart][i] = true;
                    list.add(new int[]{rStart, i});
                }
                
            }

            cStart-=step;

            // Left Col
            for (int i = rStart; i > rStart-step; i--) {
                if (isValidCell(i, cStart, rows, cols) && !isVisited[i][cStart]) {
                    isVisited[i][cStart] = true;
                    list.add(new int[]{i, cStart});
                    
                }
                
            }

            rStart-=step;
            step++;
            
        }

        return list.toArray(new int[0][]);
        
    }


    private static boolean isValidCell(int row, int col, int rowLen, int colLen ) {

        if ((row>=0 && row<rowLen) && (col>=0 && col<colLen)) {
            return true;
            
        }

        return false;
    }

    // int[][] matrix = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};

    public static  void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n = matrix[0].length;

        boolean[] rowSet = new boolean[m];
        boolean[] colSet = new boolean[n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (matrix[i][j]==0) {
                    rowSet[i]=true;
                    colSet[j]=true;

                }
                
            }  
        }

        for (int i = 0; i < m; i++) {

            for (int j = 0; j < n; j++) {

                // Row & Col Set
                if (rowSet[i]==true|| colSet[j]==true) {
                    matrix[i][j]=0;   
                }
                
            }
            
        }

        
    }

    // int[] nums = new int[]{1, 2, 3, 4};
    // Output: [24,12,8,6]


    public static  int[] productExceptSelf(int[] nums) {
        int n = nums.length;
        int result [] = new int[n];

        int prefix = 1;
        for (int i = 0; i < n; i++) {
            result[i]=prefix;
            prefix*=nums[i];
            
        }
        int suffix =1;

        for (int i = n-1; i > -1 ; i--) {
            result[i]*=suffix;
            suffix*=nums[i];
        }

        return result;
    }

    public static  int[] searchRange(int[] nums, int target) {

        int result[] = {-1, -1};

        for (int i = 0; i < nums.length; i++) {



            if (nums[i]==target && result[0] == -1) {
                result[0]=i;
                result[1]=i;
            } else if (nums[i]==target && result[1] != -1) {
                result[1] = i;
            }
            
        }
        return result;
        
    }

    public boolean canJump(int[] nums) {

        int maxReach = 0;

        for (int i = 0; i < nums.length; i++) {
            if (i>maxReach) {
                return false;
            }

            maxReach=Math.max(maxReach, i+nums[i]);
            
        }

        return true;
        
    }

    // int[] nums = new int[]{1, 2, 3, 4, 5, 6, 7};
    // int k = 3;

    public static  void rotate(int[] nums, int k) {

        int n= nums.length;
        k = k % n;

        if (k==0) {
            return ;
        }

        int index =0;
        int part[] = new int[k];

        for (int i = n-k; i < n; i++) {

            part[index++]=nums[i];
            
        }

        for (int i = n-k-1; i >=0; i--) {
            nums[i+k]=nums[i];  
        }

        for (int i = 0; i < k; i++) {
            nums[i]=part[i];  
        }

        System.out.println(Arrays.toString(nums));


        
    }

    public static  void sortColors(int[] nums) {
        int zeros = 0;
        int ones = 0;
        int twos = 0;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==0) {
                zeros++;
            }else if (nums[i]==1) {
                ones++;
            }else{
                twos++;
            }
            
        }

        for (int i = 0; i < zeros; i++) {
            nums[i]=0;
            
        }

        for (int i = zeros; i < zeros+ones; i++) {
            nums[i]=1;
            
        }

        for (int i = zeros+ones; i < nums.length; i++) {
            nums[i]=2;
            
        }

        System.out.println(Arrays.toString(nums));
        
    }

    // int[] nums = new int[]{2, 7, 9, 3, 1};
        public static  int rob(int[] nums) {
            int n = nums.length;
            if (n==1) {
                return nums[0];
            }
            int bestMoney[] = new int[n];
            bestMoney[0]=nums[0];
            bestMoney[1]=Math.max(nums[0], nums[1]);

            for (int i = 2; i < n; i++) {
                bestMoney[i]=Math.max(bestMoney[i-2]+nums[i], bestMoney[i-1]);             
            }
            return bestMoney[n-1];
        
    }



}
