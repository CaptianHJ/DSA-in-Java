import java.util.Scanner;

public class checkNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        
        int[] hash=new int[13];
        for(int i=0; i<n; i++){
            hash[arr[i]] += 1;
        }
        
        System.out.println("Enter the number of queries:");
        int q = sc.nextInt();
        System.out.println("Enter the numbers:");
        for (int i = 0; i < q; i++) {
            int number = sc.nextInt();
            System.out.println(hash[number]);
        }
    }
}