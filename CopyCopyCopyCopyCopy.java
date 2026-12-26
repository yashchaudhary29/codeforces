/**
 * Problem: CopyCopyCopyCopyCopy
 * Linkhttps://codeforces.com/problemset/problem/1325/B
 */
import java.util.HashMap;
import java.util.Scanner;

public class CopyCopyCopyCopyCopy {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        if(input.hasNextInt()){
            int t =input.nextInt();
            while(t-->0){
                int n = input.nextInt();
                int[] arr= new int[n];
                for(int i=0; i<n; i++){
                    arr[i]=input.nextInt();
                }
                HashMap<Integer, Integer> map =new HashMap<>();
                for(int num: arr){
                    map.put(num, map.getOrDefault(num, 0)+1);
                }
                System.out.println(map.size());
            }
        }
        input.close();
    }
}
