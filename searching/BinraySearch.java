package searching;

import java.util.Arrays;

public class BinraySearch {

    // 1.
    // https://leetcode.com/problems/find-smallest-letter-greater-than-target/submissions/2223826684/
    // 2.
    // https://leetcode.com/problems/find-first-and-last-position-of-element-in-sorted-array/submissions/2223869662/
    // 3.
    // https://leetcode.com/problems/peak-index-in-a-mountain-array/submissions/2223938588/
    // 3.
    // https://leetcode.com/problems/peak-index-in-a-mountain-array/submissions/2223948826/
    // 4. https://leetcode.com/problems/find-peak-element/submissions/2223949862/
    // 5.
    // https://leetcode.com/problems/find-in-mountain-array/submissions/2224201425/

    // 6.
    // https://leetcode.com/problems/search-in-rotated-sorted-array/submissions/2224348253/

    // 7.
    // https://leetcode.com/problems/search-in-rotated-sorted-array-ii/submissions/2224373153/
    public static void main(String[] args) {
        // int nums[] = { 2, 3, 5, 9, 14, 16, 18 };
        // int target = 10;
        // System.out.println(ceilNumber(nums, target));
        // System.out.println(floorNumber(nums, target));

        // char[] letters = new char[]{'c', 'f', 'j'};
        // char target = 'e';
        // System.out.println(nextGreatestLetter(letters, target));
        // int[] nums = new int[] { 5, 7, 7, 8, 8, 10 };
        // int target = 8;

        // int result[] = searchRange(nums, target);
        // System.out.println(Arrays.toString(result));
        // int[] nums = { 2, 5, 8, 12, 16, 23, 38, 45, 56, 72, 91, 103, 117, 134, 156,
        // 178, 203, 229, 258, 290, 325, 364,
        // 407, 453, 502, 554, 609, 667, 728, 792, 859, 929, 1002, 1078, 1157, 1239,
        // 1324, 1412, 1503, 1597 };

        // int target = 1597;

        // System.out.println(searchInfiniteArray(nums, target));

        int[] nums = new int[] { 4, 5, 6, 7, 0, 1, 2 };
        // int target = 3;
        // System.out.println(search(nums, target));
        System.out.println(findKRotation(nums));
    }

    private static int floorNumber(int[] nums, int target) {
        int n = nums.length;
        int start = 0;
        int end = n - 1;

        if (target < nums[0]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;

            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return end;

    }

    private static int ceilNumber(int[] nums, int target) {

        int n = nums.length;
        int start = 0;
        int end = n - 1;

        if (target > nums[n - 1]) {
            return -1;
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;

            } else if (nums[mid] > target) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return start;
    }

    public static char nextGreatestLetter(char[] letters, char target) {
        int n = letters.length;
        int start = 0;
        int end = n - 1;

        if (letters[end] <= target || letters[start] > target) {
            return letters[0];
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (letters[mid] <= target) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return letters[start];

    }

    // int[] nums = new int[]{5, 7, 7, 8, 8, 10};
    // int target = 8;
    public static int[] searchRange(int[] nums, int target) {

        int n = nums.length;
        int ans[] = { -1, -1 };

        if (n == 1 && nums[0] == target) {
            return new int[] { 0, 0 };
        }

        if (n < 2) {
            return ans;
        }

        int firstIndex = binarySearchForIndex(nums, target, true);

        if (firstIndex != -1) {
            int lastIndex = binarySearchForIndex(nums, target, false);
            return new int[] { firstIndex, lastIndex };
        }

        return ans;
    }

    private static int binarySearchForIndex(int[] nums, int target, boolean isFirstIndex) {
        int start = 0;
        int end = nums.length - 1;
        int ans = -1;

        if (isFirstIndex) {
            if (nums[start] == target) {
                return start;
            }
        } else {
            if (nums[end] == target) {
                return end;
            }
        }

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] > target) {
                end = mid - 1;
            } else if (nums[mid] < target) {
                start = mid + 1;
            } else {
                ans = mid;
                if (isFirstIndex) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }

            }
        }

        return ans;
    }

    public static int searchInfiniteArray(int[] nums, int target) {

        int start = 0;
        int end = 1;
        int n = nums.length;

        while (end < n && nums[end] < target) {
            int temp = end + 1;

            // end = prevEnd + (size of array) * 2 // multiply by 2 bcz exponential increase
            // the array size
            int calculatedEnd = end + (end - start + 1) * 2;

            end = calculatedEnd >= n ? n - 1 : calculatedEnd;

            start = temp;
        }

        return binarySearchInRange(nums, target, start, end);
    }

    private static int binarySearchInRange(int[] nums, int target, int start, int end) {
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

    public static int peakIndexInMountainArray(int[] arr) {
        int start = 0;
        int end = arr.length - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (arr[mid] < arr[mid + 1]) {
                start = mid + 1;
            } else {
                end = mid;
            }

        }

        return start;

    }

    public static int search(int[] nums, int target) {
        int pivot = findPivot(nums);

        if (pivot == -1) {
            return binarySearchInRange(nums, target, 0, nums.length - 1);
        }

        if (nums[pivot] == target) {
            return pivot;
        }

        if (target >= nums[0]) {
            return binarySearchInRange(nums, target, 0, pivot - 1);
        }

        return binarySearchInRange(nums, target, pivot + 1, nums.length - 1);
    }

    private static int findPivot(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (mid < end && nums[mid] > nums[mid + 1]) {
                return mid;
            }

            if (mid > start && nums[mid - 1] > nums[mid]) {
                return mid - 1;
            }

            if (nums[start] >= nums[mid]) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }

        }

        return -1;

    }

    private static int findPivotWithDuplicates(int[] nums) {

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {

            int mid = start + (end - start) / 2;

            if (mid < end && nums[mid] > nums[mid + 1]) {
                return mid;
            }

            if (mid > start && nums[mid - 1] > nums[mid]) {
                return mid - 1;
            }

            if (nums[mid] == nums[start] && nums[mid] == nums[end]) {
                if (start < end && nums[start] > nums[start + 1]) {
                    return start;
                }

                start++;

                if (end > start && nums[end] < nums[end - 1]) {
                    return end - 1;
                }
                end--;

            } else if (nums[start] < nums[mid] || (nums[start] == nums[mid] && nums[mid] > nums[end])) {
                start = mid + 1;
            } else {
                end = mid - 1;
            }

        }

        return -1;

    }

    private static int findKRotation(int[] nums) {

        int pivot = findPivotWithDuplicates(nums);

        if (pivot == -1) {
            return 0;
        }

        return pivot + 1;
    }
}
