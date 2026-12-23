package array;


// 2. https://leetcode.com/problems/first-missing-positive/submissions/2223127557/
// 2. https://leetcode.com/problems/first-missing-positive/submissions/2223107644/
// 3. https://leetcode.com/problems/check-if-it-is-a-good-array/submissions/2223184212/

public class Hard {
    public static void main(String[] args) {
        int[][] points = new int[][]{{0, 0}, {3, 0}, {9, 2}};
        int k = 3;

        findMaxValueOfEquation(points, k);

    }

    public static  int findMaxValueOfEquation(int[][] points, int k) {
        int n = points.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                int absValue = points[j][0]-points[i][0];
                if(absValue<=k){
                    int sum = points[i][1] + points[j][1] + absValue;
                    max = Math.max(max, sum);
                }else{
                    break;
                }
            }
            
        }
        return max;
        
    }



    private static boolean isValidEquation(int x1, int x2, int k) {
        int value = Math.abs(x1-x2);
        return value<=k;
    }

    public static int firstMissingPositive(int[] nums) {

        int n = nums.length;
        int i = 0;
        while (i < n) {
            int index = nums[i] - 1;

            if (index >= 0 && index < n && nums[index] != index + 1) {
                int temp = nums[i];
                nums[i] = nums[index];
                nums[index] = temp;

            } else {
                i++;
            }

        }

        int j = 0;

        while (j < n) {
            if (nums[j] != j + 1) {
                return j + 1;
            }

            j++;

        }

        return j + 1;

    }

    public static boolean isGoodArray(int[] nums) {
        int n = nums.length;

        int value = nums[0];

        if (n==1 && value==1) {
            return true;
        }

        for (int i = 1; i < nums.length; i++) {
            value = gcdofNum(value, nums[i]);

            if (value==1) {
                System.out.println(true);
                return true;
            }

        }

        System.out.println(false);

        return false;

    }

    private static int gcdofNum(int a, int b) {

        while (b != 0) {
            int temp = b;
            b = a % b;
            a = temp;
        }

        return a;
    }
}
