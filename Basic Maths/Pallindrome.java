import java.util.Scanner;

public class Pallindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Number:");
        int N = sc.nextInt();
        int Num = N;
        int reverseNum = 0;
        
        while (N > 0) {
            int lastDigit = N % 10;
            reverseNum  = (reverseNum*10) + lastDigit;
            N = N/10;
         }

         if (reverseNum == Num) {
            System.out.println("It is Pallindrome");
         }
         else{
            System.out.println("It is not a Pallindrome");
         }

    }
}
