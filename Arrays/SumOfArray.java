import java.util.Scanner;

public class SumOfArray{
    public static int Sum(int arr[],int n){
      int sum = 0;
      for(int i=0; i<n; i++){
        sum +=arr[i];
      }
      return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); 

        System.out.println("Enter size of array :");
        int n = sc.nextInt();
        
        int [] arr = new int[n];

        System.out.println("Enter array Elements : ");
        //Array Input
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
       
       int Result = Sum(arr,n);
       System.out.println(Result);
        
    }
}