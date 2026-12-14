/**
 * Problem: Prefix sum
 * Link: https://codeforces.com/problemset/problem/2185/B
 */

import java.util.Scanner;

public class PrefixSum {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        if(input.hasNextInt()){
            int t= input.nextInt();
            while(t-->0){
                int n= input.nextInt();
                int prev=0;
                for(int i=0; i<n;i++){
                    int a= input.nextInt();
                   prev= Math.max(prev,a);
                }
                System.out.println(prev*n);
            }
        }
        input.close();
    }
}
