import java.util.Scanner;

public class checkPalindrome {
    public static boolean check(String name,int n ,int i){
         if(i >= n/2){
            return true;
         }
         if(name.charAt(i) != name.charAt(n-i-1)){
              return false;
         }
        return check(name, n, i+1);
    }
    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);
         System.out.println("Enter Array Length :");
         int n = sc.nextInt();
         System.out.println("Enter a String : ");
         String name = sc.next();

        System.out.println(check(name, n, 0));
    }
}
