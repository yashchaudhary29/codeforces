/**
 * Problem: Restore the Permutation by Merger
 * Link: https://codeforces.com/problemset/problem/1385/B
 * 
*/

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class RestorethePermutationbyMerger {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if (input.hasNextInt()) {
            int t = input.nextInt();
            while (t-- > 0) {
                int n = input.nextInt();
                Map<Integer, Integer> map = new LinkedHashMap<>();

                for (int i = 0; i < 2 * n; i++) {
                    int a = input.nextInt();
                    map.put(a, map.getOrDefault(a, 0) + 1);
                }

                int[] ans = new int[n];
                Iterator<Integer> it = map.keySet().iterator();
                int idx = 0;
                while (it.hasNext()) {
                    ans[idx++] = it.next();
                }

                for (int i = 0; i < n; i++) {
                    if (i > 0) System.out.print(" ");
                    System.out.print(ans[i]);
                }
                System.out.println();
            }
        }
        input.close();
    }
}
