
import java.util.Scanner;


class count{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number : ");
        int N = sc.nextInt();

        int count = 0;
        int lastDigit = 0;
        while(N>0){
            lastDigit = N % 10;
            count += 1;
            N /= 10;
            System.out.println(lastDigit); //extraction of digit
        }
        
        System.out.println(count);
        
    }
}