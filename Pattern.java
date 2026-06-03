import java.util.Scanner;
public class Pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
    
    System.out.println("enter number to create pyramid");
        int num = sc.nextInt();
        // for (int i=1; i<=num; i++){
        //     for (int j=1; j<=i; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // for (int i=num; i>=1; i--){
        //     for (int j=1; j<=i; j++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }

        // for (int i=1; i<=num; i++){
        //     for (int j=1; j<=num-i; j++){
        //         System.out.print("  ");
        //     }
        //     for (int k=1; k<=i; k++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }



        // for (int i=num; i>=1; i--){
        //     for (int j=1; j<=num-i; j++){
        //         System.out.print("  ");
        //     }
        //     for (int k=1; k<=i; k++){
        //         System.out.print("* ");
        //     }
        //     System.out.println();
        // }


        //rohombus pattern 
            // for (int i=1; i<=num; i++){
            //     for (int j=1; j<i; j++){
            //         System.out.print("  ");
            //     }
            //     for (int k=1; k<=num; k++){
            //         System.out.print("* ");
            //     }
            // System.out.println();
            // } 


            // pyramid pattern 
       for (int i = 1; i <= num; i++) {
            for (int j = 1; j <= num - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("*");
            }
            System.out.println();
                    
        }
        for (int i = num - 1; i >= 1; i--) {
            for (int j = 1; j <= num - i; j++) {
                System.out.print("  ");
            }
            for (int k = 1; k <= 2*i-1; k++) {
                System.out.print("*");
            }
            System.out.println();
        }

                
sc.close();
}
}