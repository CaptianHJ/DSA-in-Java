import java.util.Scanner;


public class reverseArray{
    public static void revArray(int arr[], int l, int r){
   if(l >= r){
    return;
   }
   int temp = arr[l];
   arr[l] = arr[r];
   arr[r] = temp;

   revArray(arr,l+1,r-1);
}

public static void arrayRev(int arr[],int i, int n){
    if(i >= n/2){
        return;
    }
    int temp = arr[i];
    arr[i] = arr[n-i-1];
    arr[n-i-1] = temp;

    arrayRev(arr, i+1, n);

}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array Length :");
        int n = sc.nextInt();
         
        int arr[]=new int[n];

        System.out.println("Enter Array Elements:"); 

        for(int i=0; i<n; i++){
            arr[i] = sc.nextInt();
        }
    //  This is two pointer
    //  revArray(arr,0 , n-1);

    // This is one pointer reverse array
      arrayRev(arr, 0, n);

for (int i = 0; i < n; i++) {
    System.out.print(arr[i] + " ");
}
    }
}