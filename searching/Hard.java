package searching;

// 1. https://leetcode.com/problems/split-array-largest-sum/submissions/2224587779/

public class Hard {
    public static void main(String[] args) {
        int[] nums = new int[] { 1,2,3,4,5 };
        int k = 2;
        System.out.println(splitArray(nums, k));

    }

    public static int splitArray(int[] nums, int k) {
        int start = 0;
        int end = 0;

        for (int n : nums) {
            start = Math.max(n, start);
            end += n;
        }

        while (start < end) {
            int mid = start + (end - start) / 2;

            int sum = 0;
            int pieces = 1;

            for (int num : nums) {
                if (sum + num > mid) {
                    sum = num;
                    pieces++;
                } else {
                    sum += num;
                }
            }

            if (pieces <= k) {
                end = mid;
            } else {
                start = mid + 1;
            }

        }

        return start;
    }
}
