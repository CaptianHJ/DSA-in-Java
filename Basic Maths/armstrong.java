
import java.util.Scanner;

class armstrong{
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number:");
        int N = sc.nextInt();

        int sum = 0;
        int Num  = N;
        
        while (N > 0) {
            int lastDigit = N % 10;
            sum = sum + (lastDigit*lastDigit*lastDigit);
            N = N/10;
         }

         if (sum == Num) {
            System.out.println(sum+"  is an amstrong no.");
         }else{
            System.out.println("Not an amstrong number");
         }

        
    }
}