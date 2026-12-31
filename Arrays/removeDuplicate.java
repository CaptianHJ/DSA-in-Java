import java.util.Scanner;

public class removeDuplicate {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.println("Enter length of arr:");
        int n = sc.nextInt();

        int arr[] = new int[n];
        System.out.println("Enter arr elements : ");
        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }

        System.out.println("Total number of unique elements are :" +Remove(arr,n));
    }
    
    public static int Remove(int []arr, int n){
             int i = 0;
             for (int j=0; j<n; j++){
                if(arr[i] != arr[j]){
                   arr[i+1] = arr[j];
                   i++;
                }
             }
             return i+1;
    }
}