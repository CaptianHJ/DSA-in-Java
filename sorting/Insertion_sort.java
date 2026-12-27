
//takes an element and placed it in its correct position

import java.util.Scanner;

public class Insertion_sort {

    public static void  insertion_Sort(int []arr,int n){
        for(int i=0; i<n; i++){
            int j = i;
            while(j>0 && arr[j-1]>arr[j]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--; 
            }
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

        
        insertion_Sort(arr, n);

        for(int i=0; i<n; i++){
            System.out.print(arr[i]+" ");
        }
    }
}


//Time Complexity:
//best case: O(n)
//avg, worst case: O(ⁿ² )