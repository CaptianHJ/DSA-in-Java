
import java.util.Scanner;

public class LinearSearch {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int [] arr = {10, 2, 3 , 5, 6, 20};
        
        System.out.println("Enter number to find in the array : ");
        int n = sc.nextInt();

        int result = Linear_search(arr,n);
        System.out.println(result);
    }

    public static int  Linear_search(int []arr, int n){
        int num = -1;
        for(int i=0; i<arr.length; i++){
            if(arr[i] == n){

                num = i;
            }
        }
        return num;

    }
}
