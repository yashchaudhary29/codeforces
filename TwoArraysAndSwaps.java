import java.util.*;
public class Main{
    public static void TwoArraysAndSwaps(String[] args) {
        Scanner input = new Scanner(System.in);
        if(input.hasNextInt()){
            int t=input.nextInt();
            while(t-->0){
                int n=input.nextInt();
                int k=input.nextInt();
                int[] a = new int[n];
                int[] b = new int[n];
                for(int i=0;i<n; i++){
                    a[i]=input.nextInt();
                }
                for(int i=0;i<n; i++){
                    b[i]=input.nextInt(); 
                }
                Arrays.sort(a);
                Arrays.sort(b);
                int sum=0;
                int i=0; int j=n-1;
                while(k>0 && i<n && j>=0){
                    if(b[j]>a[i]){
                        int s=a[i];
                        a[i]=b[j];
                        b[j]=s;
                        k--;
                        j--;
                    }else{
                        break;
                    }
                    i++;
                }
                for(int val : a){
                    sum+=val;
                }
                System.out.println(sum);
            }
        }
        input.close();
    }
}
