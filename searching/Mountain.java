package searching;
//  https://leetcode.com/problems/find-in-mountain-array/submissions/2224201425/
interface MountainArray {
    int get(int index);
    int length();
}

class MountainArrayImpl implements MountainArray {
    private int[] arr;

    public MountainArrayImpl(int[] arr) {
        this.arr = arr;
    }

    @Override
    public int get(int index) {
        return arr[index];
    }

    @Override
    public int length() {
        return arr.length;
    }

}

class Solution {
    public int findInMountainArray(int target, MountainArray mountainArr) {
        int ans = -1;
        int lastIndex = mountainArr.length()-1;

        int peakIndex = peakIndexInMountainArray(mountainArr);

        ans = binarySearchForRangeWithOrderAgnostic(mountainArr, target, 0, peakIndex, true);   

        if (ans==-1) {
            ans = binarySearchForRangeWithOrderAgnostic(mountainArr, target, peakIndex+1, lastIndex, false);
        }

        return ans;
    }

        public static int peakIndexInMountainArray(MountainArray mountainArr) {
        int start = 0;
        int end = mountainArr.length() - 1;

        while (start < end) {
            int mid = start + (end - start) / 2;

            if (mountainArr.get(mid) < mountainArr.get(mid + 1)) {
                start = mid + 1;
            } else {
                end = mid;
            }
            
        }

        return start;
        
    }
        private static int binarySearchForRangeWithOrderAgnostic(MountainArray mountainArr, int target, int start, int end, boolean isAsc) {
            int ans = -1;

            while (start<=end) {
                int mid = start + (end - start) / 2;

                if (mountainArr.get(mid)==target) {
                    return mid;
                }

                if (isAsc) {
                    if (mountainArr.get(mid)>target) {
                        end = mid -1;
                    } else {
                        start = mid + 1;
                    }
                } else {
                    if (mountainArr.get(mid)>target) {
                        start = mid + 1;
                    } else {
                        end = mid -1;
                    }
                }
                
            }
        

        return ans;
    }
}

public class Mountain {
    public static void main(String[] args) {
        MountainArray mountain = new MountainArrayImpl(new int[]{1, 2, 3, 5, 3});
        check(mountain, 3, 2);
        check(mountain, 6, -1);
        check(mountain, 0, -1);

    }

    private static void check(MountainArray mountain, int target, int expected) {
        int actual = new Solution().findInMountainArray(target, mountain);
        System.out.printf("%s target=%d expected=%d actual=%d%n",
                actual == expected ? "PASS" : "FAIL", target, expected, actual);
    }
}