import java.util.Scanner;

public class FunctionalMethod {
    public static void main(String[] args) {
        Scanner sc = new  Scanner(System.in);
        int N = sc.nextInt();

        System.out.print(Sum(N));
    }

    public static int Sum(int N){
         if(N == 0){
            return 1;
         }
         return N * Sum(N-1);

    }
}
