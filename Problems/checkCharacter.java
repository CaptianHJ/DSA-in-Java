import java.util.Scanner;
public class checkCharacter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a String: ");
        String s = sc.next();
        
        int hash[]=new int[256];
        for(int i=0; i<s.length(); i++){
            
            hash[s.charAt(i)]++;
        }
        int q = sc.nextInt();
        while(q>0){
            char c= sc.next().charAt(0);
            q--;
            System.out.println(hash[c ]);
        }


    }
}
