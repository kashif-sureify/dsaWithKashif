package array;

import java.util.ArrayList;
import java.util.List;

// Medium
// 1. https://leetcode.com/problems/spiral-matrix/submissions/2222136583/
// 2. https://leetcode.com/problems/spiral-matrix-ii/submissions/2222326368/

public class Medium {

    public static void main(String[] args) {
        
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
