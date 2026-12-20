/**
 * Problem: Skibidus and Ohio
 * Link: https://codeforces.com/problemset/problem/2065/B
 */

import java.util.Scanner;

public class SkibidusandOhio{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the length of test cases: ");
        if(input.hasNextInt()){
            int t=input.nextInt();
            while(t-->0){
                System.out.print("Enter a String: ");
                String s= input.next();
                boolean k=false;
                for(int i=0; i<s.length()-1; i++){
                    if(s.charAt(i)==s.charAt(i+1)){
                        k=true;
                        break;
                    }
                }
                if(k){
                    System.out.println(1);
                }
                else{
                    System.out.println(s.length());
                }
            }
            input.close();
        }
    }
}
