import java.util.Scanner;
public class KosharyII {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while (t-- > 0) {
            long x = sc.nextLong();
            long k = sc.nextLong();

            long mn, mx;
            if (k % 2 == 0) {
                mn = 3 * k / 2;
                mx = 5 * k / 2;
            } else {
                mn = (3 * k - 1) / 2;
                mx = (5 * k + 1) / 2;
            }

            if (x >= mn && x <= mx) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }
}
