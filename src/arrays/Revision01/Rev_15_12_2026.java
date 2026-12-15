package arrays.Revision01;

import java.util.*;

public class Rev_15_12_2026 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] brr = {1, 2, 7};
        int[] ans = intersectionArray(arr, brr);
        System.out.println(Arrays.toString(ans));
    }

    public static int[] intersectionArray(int[] arr, int[] brr) {
        int m = arr.length;
        int n = brr.length;
        int i = 0, j = 0;
        List<Integer> intersection = new ArrayList<>();
        while (i < m && j < n) {
            if (arr[i] < brr[j]) {
                i++;
            } else if (arr[i] > brr[j]) {
                j++;
            } else {
                intersection.add(arr[i]);
                i++;j++;
            }
            if (i > m || j > n) break;
        }

        int[] temp = new int[intersection.size()];
        i = 0;
        for (int ele : intersection) {
            temp[i++] = ele;
        }
        return temp;
    }

    public static int[] unionArray(int[] arr, int[] brr) {
        int m = arr.length;
        int n = brr.length;
        int i = 0, j = 0, k = 0;
        List<Integer> union = new ArrayList<>();
        while (i < m && j < n) {
            if (arr[i] <= brr[j]) {
                if (union.isEmpty() || union.get(union.size()-1) != arr[i]) {
                    union.add(arr[i]);
                }
                i++;
            } else {
                if (union.isEmpty() || union.get(union.size()-1) != brr[j]) {
                    union.add(brr[j]);
                }
                j++;
            }
        }

        while (i < m) {
            if (union.isEmpty() || union.get(union.size()-1) != arr[i]) {
                union.add(arr[i]);
            }
            i++;
        }

        while (j < n) {
            if (union.isEmpty() || union.get(union.size()-1) != brr[j]) {
                union.add(brr[j]);
            }
            j++;
        }

        int[] temp = new int[union.size()];
        i = 0;
        for (int ele : union) {
            temp[i++] = ele;
        }
        return temp;
    }

    public static int missingNumber(int[] arr) {
        int n = arr.length;
        // Method 1 -
//        int actualSum = 0;
//        for (int i = 0; i < n; i++) {
//            actualSum += arr[i];
//        }
//        int expectedSum = (n * (n+1)) / 2;
//        return expectedSum-actualSum;

        // Method 2 -
//        int actualSum = 0;
//        int expectedSum = 0;
//        for (int i = 0; i < n; i++) {
//            expectedSum+=i;
//            actualSum += arr[i];
//        }
//        expectedSum += n;
//        return expectedSum-actualSum;

        // Method 3 -
        int xor1 = 0;
        int xor2 = 0;
        for (int i = 0; i < n; i++) {
            xor1^=i;
            xor2 ^= arr[i];
        }
        xor1 ^= n;
        return xor1^xor2;
    }

    public static int removeDuplicate(int[] arr) {
        int n = arr.length;
        // Method 1 -
//        List<Integer> temp = new ArrayList<>();
//        for (int ele : arr) {
//            boolean alreadyPre = false;
//            for (int val : temp) {
//                if (val == ele) {
//                    alreadyPre = true;
//                    break;
//                }
//            }
//            if (!alreadyPre) {
//                temp.add(ele);
//            }
//        }
//        return temp.size();

        // Method 2 -
//        Set<Integer> set = new LinkedHashSet<>();
//        for (int ele : arr) {
//            set.add(ele);
//        }
//        int i = 0;
//        for (int ele : set) {
//            arr[i++] = ele;
//        }
//        return set.size();

        // Method 3 -
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (arr[i] != arr[j]) {
                int temp = arr[i];
                arr[i] = arr[j+1];
                arr[j+1] = temp;
                j++;
            }
        }
        return j+1;
    }

    public static void moveZeros(int[] arr) {
        int n = arr.length;
        // Method 1 -
//        int[] temp = new int[n];
//        int idx = 0;
//        for (int i = 0; i < n; i++) {
//            if (arr[i] != 0) temp[idx++] = arr[i];
//        }
//
//        for (int i = 0; i < n; i++) {
//            arr[i] = temp[i];
//        }

        // Method 2 -
        int j = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
    }
}
