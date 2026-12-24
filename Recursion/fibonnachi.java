import java.util.Scanner;

public class fibonnachi {

    public static int F(int n){
        if(n <= 1){
            return n;
        }

        int last = F(n-1);
        int secondLast = F(n-2);

        return last + secondLast;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the position Number : ");
        int n = sc.nextInt();

        System.out.println(F(n));

    }
}
