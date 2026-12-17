package arrays.Revision01;

import java.util.ArrayList;
import java.util.List;

public class Rev_17_12_2026 {
    public static void main(String[] args) {
        int n = 3;
        List<Integer> ans = getRow(n);
        System.out.println(ans);
    }

    public static List<Integer> getRow(int n) {
        List<Integer> list = new ArrayList<>();
        long ans = 1;

        for (int i = 0; i <= n; i++) {
            list.add((int) ans);
            ans = ans * (n - i) / (i + 1);
        }

        return list;


//        List<List<Integer>> list = new ArrayList<>();
//        for (int i = 0; i <= n; i++) {
//            List<Integer> l = new ArrayList<>();
//            for (int j = 0; j <= i; j++) {
//                if (j == 0 || j == i) {
//                    l.add(1);
//                } else {
//                    l.add(list.get(i-1).get(j-1)+list.get(i-1).get(j));
//                }
//            }
//            list.add(l);
//        }
//        return list.get(n);
    }

}
