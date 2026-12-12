public class Pyramid {
    public static void main(String[] args) {
        int n=4;
        int m=5;
        //halfPyramid
        // for (int i = 1; i <=n; i++) {
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //ulta Pyramid
        // for (int i = n; i >=1; i--) {
        //     for (int j = 1; j <=i; j++) {
        //         System.out.print("*");
        //     }
        //     System.out.println();
        // }

        //iverted Half pyramid
        
         for (int i = 1; i <=n; i++) {
            //spaces
            for(int j=1; j <=n-i ; j++){
               System.out.print(" ");
            }
            //stars
            for (int j = 1; j <=i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
