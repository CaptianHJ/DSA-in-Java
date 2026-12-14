import java.util.Scanner;

public class sumOfN {
    
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();

    printSum(N,0);
  
}

public static void printSum(int N, int sum){
    if (N < 0){
        System.out.println(sum);
        return ;
    }

    printSum(N-1, sum+N);


}
}
