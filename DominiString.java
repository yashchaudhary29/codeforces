import java.util.Scanner;

public class DominiString{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int t = input.nextInt();
        while (t-- > 0) {
            int n = input.nextInt();
            String s=input.next();
            int ans = 1;
            for (int i = 1; i < n; i++) {
                if (s.charAt(i) == s.charAt(0)) {
                    ans++;
                } else {
                    break;
                }
            }
            System.out.println(ans);
            
      
        }
        input.close();
    }
}
