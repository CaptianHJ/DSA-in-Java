import java.util.Scanner;

// Select minimum and swap
public class selection_sort {
    public static  void Selection_Sort(int[] arr, int n){

        for(int i=0; i<=n-2; i++){
            int minimum = i;
            for(int j=i; j<=n-1; j++){
                if(arr[j] < arr[minimum]){
                    minimum = j;
                }
            }
            //swap
            int temp = arr[minimum];
            arr[minimum] = arr[i];
            arr[i] = temp;

        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter length of array:");
        int n = sc.nextInt();

        int [] arr = new int [n];

        System.out.println("Enter array elements:");
        for(int i=0; i<n; i++){
            arr [i] = sc.nextInt();
        }

        
        Selection_Sort(arr, n);

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }

    }
    
}


//Time Complexity:

//best,avg, worst case: O(ⁿ² )