/**
 * Problem: Ordinary Number
 * Link: https://codeforces.com/problemset/problem/1520/B
 */

import java.util.Scanner;

public class OrdinaryNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            int n = sc.nextInt();
            int temp = n;
            int digits = 0;
            int first = 0;
            while (temp > 0) {
                first = temp % 10;
                temp /= 10;
                digits++;
            }
            int ans = (digits - 1) * 9 + first;
            int rep = 0;
            for (int i = 0; i < digits; i++) {
                rep = rep * 10 + first;
            }
            if (n < rep) ans--;

            System.out.println(ans);
        }
        sc.close();
    }
}
