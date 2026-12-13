/**
 * Problem: Different String
 * Link: https://codeforces.com/problemset/problem/1971/B
 */

import java.util.Scanner;

public class DifferentString {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        if (!scanner.hasNextInt()) {
            return;
        }

        int t = scanner.nextInt();
        while (t-- > 0) {
            String s = scanner.next();
            char[] arr = s.toCharArray();
            int diffIndex = -1;

            for (int i = 1; i < arr.length; i++) {
                if (arr[i] != arr[0]) {
                    diffIndex = i;
                    break;
                }
            }

            if (diffIndex == -1) {
                System.out.println("NO");
            } else {
                char temp = arr[0];
                arr[0] = arr[diffIndex];
                arr[diffIndex] = temp;
                System.out.println("YES");
                System.out.println(new String(arr));
            }
        }

        scanner.close();
    }
}
