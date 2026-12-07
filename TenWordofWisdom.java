/**
 * Problem: Ten Word of Wisdom
 * Link: https://codeforces.com/problemset/problem/1850/B
 */

import java.util.Scanner;
public class TenWordsofWisdom{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        if(input.hasNextInt()){
            int t = input.nextInt();
            while(t-->0){
                int n=input.nextInt();
                int x=-1, y=-1;
                for(int i=0; i<n; i++){
                    int a=input.nextInt();
                    int b=input.nextInt();
                    if(a<=10 && b>y){
                        x=i;
                        y=b;
                    }
                }
                System.out.println(x+1);
            }
        }
        input.close();
    }
}
