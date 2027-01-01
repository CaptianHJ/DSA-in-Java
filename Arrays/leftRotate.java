import java.util.Scanner;

public class leftRotate {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        System.out.println("ENter Array length:");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Enter array elements:");
        for (int i=0; i<n; i++){
            arr[i] = sc.nextInt();

        }

        left(arr,n);
        
        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }

    public static void left(int [] arr, int n) {
        int temp = arr[0];
        for(int i=1; i<n; i++){
            int temp2 = arr[i];
            arr[i] = arr[i-1];
            arr[i-1] = temp2;
        }
        arr[n-1] = temp;
    }
}
