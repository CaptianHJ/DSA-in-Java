import java.util.Scanner;

public class factorial {
      public static int f(int N){
          if(N == 0){
            return 1;
          }
          return N * f(N-1);
    }
   
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    
   
   
    // functional method
    System.out.println(f(N));
    
}
}
