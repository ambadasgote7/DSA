package arrays.Revision01;

import java.util.Arrays;

public class Rev_14_12_2026 {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4,5};
        rightRotate(arr, 2);
        System.out.println(Arrays.toString(arr));
    }

    public static void rightRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
//        // Method 1
//       int[] temp = new int[n];
//        for (int i = 0; i < n; i++) {
//            if (i < k) temp[i] = arr[n-k+i];
//            else temp[i] = arr[i-k];
//        }
//        for (int i = 0; i < n; i++) {
//            arr[i] = temp[i];
//        }

        // Method 2 -
        reverse(arr, 0, n-k-1);
        reverse(arr, n-k, n-1);
        reverse(arr, 0, n-1);
    }

    public static void leftRotate(int[] arr, int k) {
        int n = arr.length;
        k = k % n;
//        // Method 1
//       int[] temp = new int[n];
//
//        for (int i = 0; i < n; i++) {
//            if (i < k) temp[n-k+i] = arr[i];
//            else temp[i-k] = arr[i];
//        }
//        for (int i = 0; i < n; i++) {
//            arr[i] = temp[i];
//        }

        // Method 2 -
        reverse(arr, 0, k-1);
        reverse(arr, k, n-1);
        reverse(arr, 0, n-1);
    }

    public static void reverse(int[] arr, int i, int j) {
        while (i < j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;j--;
        }
    }

    public static int findMaxConsecutiveOnes(int[] arr) {
        int n = arr.length;
//        // Method 1 -
//        int mx = 0;
//        for (int i = 0; i < n; i++) {
//            int count = 0;
//            for (int j = i; j < n; j++) {
//                if (arr[j] == 1) count++;
//                else break;
//            }
//            mx = Math.max(count, mx);
//        }
//        return mx;

        // Method 2 -
        int mx = 0, count = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == 1) {
                count++;
                mx = Math.max(count, mx);
            }
            else {
                count = 0;
            }
        }
        return mx;
    }

    public static int secondLargest(int[] arr) {
        int n = arr.length;
//        // Method 1 - Sorting and looping from back
//        Arrays.sort(arr);
//        int mx = arr[n-1];
//        int secMx = Integer.MIN_VALUE;
//        for (int i = n-2; i >= 0; i--) {
//            if (arr[i] != mx) {
//                secMx = arr[i];
//                break;
//            }
//        }
//        return secMx;

//        // Method 2 - Using two loops
//        int mx = Integer.MIN_VALUE;
//        for (int i = 0; i < n; i++) {
//            if (arr[i] > mx) mx = arr[i];
//        }
//        int secMx = Integer.MIN_VALUE;
//        for (int i = 0; i < n; i++) {
//            if (arr[i] != mx && arr[i] > secMx) secMx = arr[i];
//        }
//        return secMx;

        // Method 3 - Using single loops
        int mx = Integer.MIN_VALUE;
        int secMx = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] > mx) {
                secMx = mx;
                mx = arr[i];
            } else  if (arr[i] != mx && arr[i] > secMx) {
                secMx = arr[i];
            }
        }
        return secMx;
    }

    public static int largestElement(int[] arr) {
        int mx = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > mx) mx = arr[i];
        }
        return mx;
    }

    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }
}
