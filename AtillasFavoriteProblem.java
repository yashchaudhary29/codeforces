/**
 * Problem:- Atilla's Favorite Problem
 * Link:- https://codeforces.com/problemset/problem/1760/B
 */
import java.util.*;
public class AtillasFavoriteProblem{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if(input.hasNextInt()){
            int t= input.nextInt();
            while(t-->0){
                int n=input.nextInt();
                String s=input.next();
                int max=0;
                for(int i=0; i<s.length(); i++){
                    char ch=s.charAt(i);
                    int p=(ch-'a')+1;
                    max=Math.max(max, p);
                }
                System.out.println(max);
            }
        }
        input.close();
    }

}
