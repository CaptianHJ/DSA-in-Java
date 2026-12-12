public class maxElement {
    public static void main(String[] args) {
        int[] arr = {11,2,63,23,12,56};
        
        int Max = Integer.MIN_VALUE;

        for (int i = 0; i < arr.length; i++) {
            if(Max < arr[i]){
                Max = arr[i];
            }
        }
        System.out.println(Max);
    }
}
