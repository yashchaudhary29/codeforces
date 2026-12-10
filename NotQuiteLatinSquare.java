/**
*Problem: Not Quite Latin Square
Link: https://codeforces.com/problemset/problem/1915/B
*
 */
import java.util.Scanner;

public class NotQuiteLatinSquare {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        if(input.hasNextInt()){
            int n=input.nextInt();
            while(n-->0){
                char[][] ch=new char[3][3];
                for(int i=0; i<3; i++){
                    for(int j=0; j<3; j++){
                        ch[i][j]=input.next().charAt(0);
                    }
                }
                char missing='?';
                for(int i=0; i<3; i++){
                    for(int j=0; j<3; j++){
                        if(ch[i][j]=='?'){
                            boolean hasA = false, hasB = false, hasC = false;
                            for (int col = 0; col < 3; col++) {
                                if (ch[i][col] == 'A') hasA = true;
                                else if (ch[i][col] == 'B') hasB = true;
                                else if (ch[i][col] == 'C') hasC = true;
                            }

                            if (!hasA) missing = 'A';
                            else if (!hasB) missing = 'B';
                            else missing = 'C';
                        }
                    }
                }
                System.out.println(missing);
            }
        }
        input.close();
    }
}
