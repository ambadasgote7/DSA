package arrays.Revision01;

import java.util.*;

public class Rev_16_12_2026 {
    public static void main(String[] args) {
        int[] arr = {3,1,-2,-5,2,-4};
        int[] ans = rearrangeArray(arr);
        System.out.println(Arrays.toString(ans));
    }

    public static List<List<Integer>> generate(int n) {
        List<List<Integer>> list = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> l = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    l.add(1);
                } else {
                    l.add(list.get(i-1).get(j-1)+list.get(i-1).get(j));
                }
            }
            list.add(l);
        }
        return list;
    }

    public static List<Integer> spiralOrder(int[][] arr) {
        List<Integer> ans = new ArrayList<>();
        int m = arr.length, n = arr[0].length;
        int minR = 0, maxR = m-1;
        int minC = 0, maxC = n-1;
        while (minR <= maxR && minC <= maxC) {
            for (int j = minC; j <= maxC; j++) {
                ans.add(arr[minR][j]);
            }
            minR++;
            if (minR > maxR || minC > maxC) break;
            for (int i = minR; i <= maxR; i++) {
                ans.add(arr[i][maxC]);
            }
            maxC--;
            if (minR > maxR || minC > maxC) break;
            for (int j = maxC; j >= minC; j--) {
                ans.add(arr[maxR][j]);
            }
            maxR--;
            if (minR > maxR || minC > maxC) break;
            for (int i = maxR; i >= minR; i--) {
                ans.add(arr[i][minC]);
            }
            minC++;
            if (minR > maxR || minC > maxC) break;
        }
        return ans;
    }

    public static int[] rearrangeArray(int[] arr) {
        int n = arr.length;
        int[] ans = new int[n];
        int pIdx = 0;
        int nIdx = 1;
        for (int i = 0; i < n; i++) {
            if (arr[i] > 0) {
                ans[pIdx] = arr[i];
                pIdx+=2;
            } else {
                ans[nIdx] = arr[i];
                nIdx += 2;
            }
        }
        return ans;
    }

    public static List<Integer> leaders(int[] arr) {
        int n = arr.length;

        // Method 2 -
        List<Integer> ans = new LinkedList<>();
        int max = arr[n-1];
        ans.add(max);
        for (int i = n-2; i >= 0; i--) {
            if (arr[i] > max) {
                max = arr[i];
                ans.add(max);
            }
        }
        return ans.reversed();

//        // Method 1 - Brute
//        List<Integer> ans = new LinkedList<>();
//        for (int i = 0; i < n; i++) {
//            boolean flag = true;
//            for (int j = i+1; j < n; j++) {
//                if (arr[i] < arr[j]) {
//                    flag = false;
//                    break;
//                }
//            }
//            if (flag) ans.add(arr[i]);
//        }
//        return ans;
    }

    public static int majorityElement(int[] arr) {
        int n = arr.length;

        // Method 3 - using time-O(n) and space - O(1)
        int count = 0, ele = 0;
        for (int i = 0; i < n; i++) {
            if (count==0) {
                count++;
                ele = arr[i];
            } else if (ele == arr[i]) {
                count++;
            } else count--;
        }
        int actualCount = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] == ele) actualCount++;
        }
        return actualCount > n/2 ? ele : -1;

//        // Method 2 - Using time- O(n)  and space-O(d) where d is distinct ele
//        Map<Integer, Integer> map = new HashMap<>();
//        for (int i = 0; i < n; i++){
//            map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
//        }
//        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
//            if (entry.getValue() > n/2) return entry.getKey();
//        }
//        return -1;



//        // Method 1 - Using O(n log n )time
//        Arrays.sort(arr);
//        return arr[n/2];
    }
}
