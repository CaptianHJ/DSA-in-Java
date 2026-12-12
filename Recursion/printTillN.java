import java.util.Scanner;

public class printTillN {
   
    public static void print(int N ,int i){
        if (i > N){
            return;
        }
        System.out.println(i);
        
        print(N,i+1);

    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    int i=1;
     print(N,i);
}
}
