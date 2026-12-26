package searching;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

// 1. https://leetcode.com/problems/sqrtx/submissions/2224612048/
// 2. https://leetcode.com/problems/guess-number-higher-or-lower/submissions/2224644912/
// 3. https://leetcode.com/problems/first-bad-version/submissions/2224672336/
// 4. https://leetcode.com/problems/two-sum-ii-input-array-is-sorted/submissions/2224969850/
// 5. https://leetcode.com/problems/valid-perfect-square/submissions/2225021873/
// 6. https://leetcode.com/problems/arranging-coins/submissions/2225046351/
// 7. https://leetcode.com/problems/find-smallest-letter-greater-than-target/submissions/2223826684/
// 8. https://leetcode.com/problems/kth-missing-positive-number/submissions/2225079265/
// 9. https://leetcode.com/problems/search-insert-position/submissions/2225091918/
// 10. https://leetcode.com/problems/peak-index-in-a-mountain-array/submissions/2223948826/
// 11. https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/submissions/2225116108/
// 11_1. https://leetcode.com/problems/count-negative-numbers-in-a-sorted-matrix/submissions/2225127756/
// 12. https://leetcode.com/problems/intersection-of-two-arrays/submissions/2225173963/
// 13. https://leetcode.com/problems/intersection-of-two-arrays-ii/submissions/2225243047/
// 14. https://leetcode.com/problems/fair-candy-swap/submissions/2225391581/

public class Easy {
    public static void main(String[] args) {
        // System.out.println(mySqrt(17));

        // System.out.println(firstBadVersion(9));
        // int nums[] = { 5, 25, 75 };
        // int value[] = twoSum(nums, 100);
        // System.out.println(Arrays.toString(value));

        // System.out.println(arrangeCoins(5));

        // int[][] grid = new int[][] { { 4, 3, 2, -1 }, { 3, 2, 1, -1 }, { 1, 1, -1, -2
        // }, { -1, -1, -2, -3 } };

        // System.out.println(countNegatives2(grid));
        int[] aliceSizes = new int[] { 1, 2,5 };
        int[] bobSizes = new int[] { 2, 4 };

        int result[] = fairCandySwap(aliceSizes, bobSizes);
        System.out.println(Arrays.toString(result));
    }

    public static int mySqrt(int x) {

        if (x == 1) {
            return x;
        }
        int start = 0;
        int end = x / 2;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if ((long) mid * mid == x) {
                return mid;
            }

            if ((long) mid * mid < x) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return start - 1;

    }

    public static int guessNumber(int n) {
        int start = 1;
        int end = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int value = guess(mid);

            if (value == 0) {
                return mid;
            }

            if (value == -1) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return 0;

    }

    private static int guess(int num) {
        int target = 6;

        if (num == target) {
            return 0;
        } else if (num > target) {
            return -1;
        } else {
            return 1;
        }
    }

    public static int firstBadVersion(int n) {
        int start = 1;
        int end = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (isBadVersion(mid)) {
                end = mid;
            } else {
                start = mid + 1;
            }

        }

        return start;

    }

    private static boolean isBadVersion(int version) {
        int firstBadVersion = 5;
        return version >= firstBadVersion;
    }

    public static int[] twoSum(int[] numbers, int target) {
        int n = numbers.length;

        if (n == 2) {
            if (numbers[0] + numbers[1] == target) {
                return new int[] { 1, 2 };
            }
        }

        int result[] = new int[2];

        for (int i = 0; i < n - 1; i++) {
            int secondIndex = findOtherAddendIndex(numbers, target - numbers[i], i + 1, n - 1);

            if (secondIndex != -1) {
                result[0] = i + 1;
                result[1] = secondIndex;
                return result;
            }

        }

        return result;
    }

    private static int findOtherAddendIndex(int[] numbers, int target, int start, int end) {

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (numbers[mid] == target) {
                return mid + 1;
            }

            if (numbers[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return -1;
    }

    public static boolean isPerfectSquare(int num) {
        int start = 1;
        int end = num / 2;

        if (num == 1) {
            return true;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if ((long) mid * mid == num) {
                return true;
            }

            if ((long) mid * mid > num) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }

        return false;

    }

    public static int arrangeCoins(int n) {
        int start = 1;
        int end = n;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            long sum = ((long) mid * (mid + 1)) / 2;

            if (sum == n) {
                return mid;
            }

            if (sum < n) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return end;

    }

    public static int findKthPositive(int[] arr, int k) {
        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            int missing = arr[mid] - 1 - mid;

            if (missing < k) {
                start = mid + 1;

            } else {
                end = mid - 1;
            }

        }

        return end + 1 + k;

    }

    public static int searchInsert(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }
        return start;
    }

    // int[][] grid = new int[][]{{4, 3, 2, -1}, {3, 2, 1, -1}, {1, 1, -1, -2}, {-1,
    // -1, -2, -3}};

    public static int countNegatives(int[][] grid) {
        int rEnd = grid.length - 1;
        int col = grid[0].length - 1;
        int row = 0;
        int count = 0;

        while (row <= rEnd && col >= 0) {

            if (grid[row][col] < 0) {
                count += (rEnd - row + 1);
                col--;
            } else {
                row++;
            }

        }

        return count;

    }

    public static int countNegatives2(int[][] grid) {
        int count = 0;

        for (int[] row : grid) {
            int cEnd = grid[0].length - 1;
            int cStart = 0;
            int negativeIndex = -1;
            while (cStart <= cEnd) {
                int cMid = cStart + (cEnd - cStart) / 2;

                if (row[cMid] < 0) {
                    negativeIndex = cMid;
                    cEnd = cMid - 1;
                } else {
                    cStart = cMid + 1;
                }

            }
            if (negativeIndex != -1) {
                count += (row.length - negativeIndex);

            }
        }

        return count;

    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        int n1 = nums1.length;
        int n2 = nums2.length;

        if (n1 < n2) {
            return intersection(nums2, nums1);
        }
        Arrays.sort(nums1);

        HashSet<Integer> hs = new HashSet<>();

        for (int i = 0; i < n2; i++) {
            int index = binarySearch(nums1, nums2[i]);

            if (index != -1) {
                hs.add(nums2[i]);
            }

        }

        int[] arr = new int[hs.size()];
        int i = 0;
        for (int num : hs) {
            arr[i++] = num;
        }
        return arr;

    }

    private static int binarySearch(int[] nums, int target) {
        int start = 0;
        int end = nums.length - 1;
        int result = -1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            if (nums[mid] < target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return result;
    }

    public static int[] intersect(int[] nums1, int[] nums2) {

        int n1 = nums1.length;
        int n2 = nums2.length;

        if (n1 < n2) {
            return intersect(nums2, nums1);
        }
        Arrays.sort(nums1);

        HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> result = new ArrayList<>();

        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);

        }

        for (int i : nums2) {
            int index = binarySearch(nums1, i);

            if (index != -1) {
                int value = map.get(i);
                map.put(i, map.get(i) - 1);
                if (value > 0) {
                    result.add(i);
                }

            }

        }

        System.out.println(result);

        int[] arr = new int[result.size()];
        for (int i = 0; i < result.size(); i++) {
            arr[i] = result.get(i);
        }
        return arr;
    }

    public static int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
        int[] result = { -1, -1 };

        int sumA = 0;
        int sumB = 0;

        for (int a : aliceSizes) {
            sumA += a;

        }

        for (int b : bobSizes) {
            sumB += b;
        }

        Arrays.sort(bobSizes);

        for (int a : aliceSizes) {
            int target = a + (sumB - sumA) / 2;
            int index = binarySearch(bobSizes, target);

            if (index != -1) {
                return new int[] { a, target };
            }

        }

        return result;

    }

}
