
import java.util.Scanner;

public class printNames{
    
    public static void printName(int N,int i){
        if (i > N){
            return;
        }
        System.out.println("Harsh");
        
        printName(N,i+1);

    }
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();

  int i=1;
  printName(N,i);
}
}