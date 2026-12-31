
import java.util.Scanner;

public class SecondLargestElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Array size: ");
        int n = sc.nextInt();

        int [] arr = new int[n];
        System.out.println("Eneter Array elements: ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        int results = Largest(arr, n);
        System.out.println(results);

    }

    public static int Largest(int []arr, int n){
        int largest = arr[0];
        int secondLargest = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            if(arr[i] > secondLargest && arr[i] < largest){
                arr[i] = secondLargest;
                
            }
            
        }

        


     return secondLargest;
    }
}
