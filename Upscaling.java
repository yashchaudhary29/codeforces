/**
 * Problem: Upscaling
 * Link: https://codeforces.com/problemset/problem/1950/B
 */

import java.util.Scanner;


public class Upscaling{
    public static void main(String[] args){
        Scanner input =new Scanner(System.in);
        if(input.hasNextInt()){
            int t=input.nextInt();
            while(t-->0){
                int n=input.nextInt();
                char[][] arr=new char[2*n][2*n];
                for(int i=0; i<2*n-1; i=i+2){
                    boolean flag=((i/2)%2==0);
                    for(int j=0; j<2*n-1; j=j+2){
                        if(flag){
                            arr[i][j]='#';
                            arr[i][j+1]='#';
                            arr[i+1][j]='#';
                            arr[i+1][j+1]='#';
                            flag=false;
                        }
                        else{
                            arr[i][j]='.';
                            arr[i][j+1]='.';
                            arr[i+1][j]='.';
                            arr[i+1][j+1]='.';
                            flag=true;
                        }
                    }
                }
                for(int i=0; i<2*n; i++){
                    for(int j=0; j<2*n; j++){
                        System.out.print(arr[i][j]);
                    }
                    System.out.println();
                }
            }
        }
        input.close();
    }
}
