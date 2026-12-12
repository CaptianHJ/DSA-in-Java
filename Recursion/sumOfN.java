import java.util.Scanner;

public class sumOfN {
    public static int f(int N){
          if(N == 0){
            return 0;
          }
          return N + f(N-1);
    }
    //  public static void print(int i,int sum){
        
    //     if (i < 1){
    //          System.out.println(sum);
    //         return;
    //     }
        
        
    //     print(i-1, sum+i);
       

    // }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    
   
    //  print(N,0);

    // functional method
    System.out.println(f(N));
}
}
