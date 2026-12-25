import java.util.Scanner;

public class bubble_sort {
    //push the max to the last by adjacent swaps
    public static void Bubble_Sort(int []arr, int n){
        for(int i=n-1; i>=0; i--){
          // for best case
          int didSwap = 0;

            for (int j=0; j<=i-1; j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = 1;
                }
                
            }
            if(didSwap == 0){
                    break;
                }
                System.out.println("Runs");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter length of array :");
        int n = sc.nextInt();

        int arr[] = new int [n];
        System.out.println("Enter array elements :");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        Bubble_Sort(arr, n);

        for(int i =0 ; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}


//Time Complexity:
//best case: O(n)
//avg, worst case: O(ⁿ² )