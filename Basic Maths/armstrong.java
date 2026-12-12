
import java.util.Scanner;

class armstrong{
     public static boolean isArmstrong(int x) {
        int Num = x;
        int Sum = 0;
        while(x > 0){
            int lastDigit = x % 10;
            Sum = Sum + (lastDigit * lastDigit * lastDigit);

            x = x/10;
        }
       if(Num == Sum){
        System.out.println();
                return true;
            }
            return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x =sc.nextInt();

        System.out.println(isArmstrong(x)); 
        
    }
}