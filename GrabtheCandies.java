/**
 * Problem: Grab the Candies
 * Link: https://codeforces.com/problemset/problem/1807/B
 */

import java.util.Scanner;

public class GrabtheCandies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int[] a = new int[n];
            int even=0, odd=0;
            for (int i = 0; i < n; i++) {
                a[i] = sc.nextInt();
                if (a[i] % 2 == 0) {
                    even+=a[i];
                } else {
                    odd+=a[i];
                }
            }
            System.out.println(even > odd ? "YES" : "NO");
        }
        sc.close();
    }
}
