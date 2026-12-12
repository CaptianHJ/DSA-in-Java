
import java.util.Scanner;


public class Function{
    // public static int printMyName(int a, int b){
    //    int multiplication=a*b;
    //    return multiplication;
    // }

    public static int findFactorial(int n){
        int factorial =1;

        for(int i=n; i>=1; i--){
            factorial=factorial * i;
            
        }
         return factorial;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
         
        int n = sc.nextInt();

        System.out.println(findFactorial(n));
       
    }
}