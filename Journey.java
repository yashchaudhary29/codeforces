
/**
 * Problem: Journey
 * Link: https://codeforces.com/problemset/problem/2051/B
 */


import java.util.Scanner;

public class Journey {
    public static void main(String[] args) {
        
        Scanner input= new Scanner(System.in);
        System.out.print("Enter the number of test cases: ");
        if(input.hasNextInt()){
            int t=input.nextInt();
            while(t-->0){
                System.out.print("total Distance km: ");
                int n=input.nextInt();
                System.out.print(" Distance of first day in km: ");
                int a=input.nextInt();
                System.out.print("Distance of Second day in km: ");
                int b= input.nextInt();
                System.out.print("Distance of third day in km: ");
                int c=input.nextInt();
                int count=0;
                while(n>0){
                        if(n>0){
                            n=n-a;
                            count++;
                        }
                        if(n>0){
                            n=n-b;
                            count++;
                        }
                        if(n>0){
                            n=n-c; 
                            count++;
                        }
                }
                    System.out.println("Total Days to cover all Distance: "+count);
            }
        }
    }
}
