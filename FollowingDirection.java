/**
 * Problem: Following Direction
 * Link: https://codeforces.com/problemset/problem/1791/B
 */


import java.util.Scanner;
public class FollowingDirection {
    public static void main(String[] args) {
        Scanner input= new Scanner(System.in);
        if(input.hasNextInt()){
            int t=input.nextInt();
            while(t-->0){
                int n=input.nextInt();
                String s=input.next();
                int U=0;
                int R=0;
                boolean c=false;
                for(int i=0; i<s.length(); i++){
                    if(s.charAt(i)=='U'){
                        U++;
                    }
                    else if(s.charAt(i)=='D'){
                        U--;
                    }
                    else if(s.charAt(i)=='L'){
                        R--;
                    }else{
                        R++;
                    }
                    if(U==1 && R==1){
                        c=true;
                    }
                }
                if(c){
                    System.out.println("YES");
                }
                else{
                    System.out.println("NO");
                }
                
            }
        }
      input.close();
    }
}
