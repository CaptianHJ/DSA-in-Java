import java.util.Scanner;

public class checkArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter Array length:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.print("Enter array Elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println(check(arr,n));
    }

    public static boolean check(int [] arr, int n){
          for(int i=1; i<n; i++){
            if(arr[i] >= arr[i-1]){

            }
            else{
                return false;
            }
          }
          return  true;
    }
}
