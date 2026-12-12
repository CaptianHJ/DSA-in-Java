import java.util.Scanner;

public class Nto1 {
     
    public static void print(int N,int i){
        
        if (i > N){
            return;
        }
        
        print(N,i+1);
        System.out.println(i);

    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    int i=1;
     print(N,i);
}
}
