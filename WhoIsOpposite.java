/**
 * Problem: Who's Opposite
 * Link: https://codeforces.com/problemset/problem/1560/B
 */

import java.io.*;
import java.util.*;

public class WhoIsOpposite {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine().trim());
        StringBuilder out = new StringBuilder();

        while (t-- > 0) {
            st = new StringTokenizer(br.readLine());
            int a = Integer.parseInt(st.nextToken());
            int b = Integer.parseInt(st.nextToken());
            int c = Integer.parseInt(st.nextToken());

            int half = Math.abs(a - b);
            int n = 2 * half;

            if (a > n || b > n || c > n) {
                out.append(-1).append('\n');
            } else {
                int d = (c <= half) ? (c + half) : (c - half);
                out.append(d).append('\n');
            }
        }

        System.out.print(out.toString());
    }
}
