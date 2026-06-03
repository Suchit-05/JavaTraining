import java.util.Scanner;
public class While {
    public static void main(String[] args) {
        //palindrome number
        Scanner sc = new Scanner(System.in);
        // System.out.println("enter number to check palindrome or not");
        // int num = sc.nextInt();
        // int originalNum = num;
        // int rev = 0;
        // while (num > 0){
        //     int rem = num % 10;
        //     rev = rev * 10 + rem;
        //     num = num / 10;
        // }
        // if (rev == originalNum){
        //         System.out.println("palindrome number");
        //     } else {
        //         System.out.println("not a palindrome number");
        //     }


        //count digits in a number
        // System.out.println("enter number to count digits");
        // int num = sc.nextInt();
        // int count = 0;
        // while (num > 0){
        //     num = num / 10;
        //     count++;
        // }
        // System.out.println("number of digits: " + count);

        //sum of digits in a number
        // System.out.println("enter number to sum digits");
        // num = sc.nextInt();
        // int sum = 0;
        // while (num > 0){
        //     int rem = num % 10;
        //     sum = sum + rem;
        //     num = num / 10;
        // }
        // System.out.println("sum of digits: " + sum);

        //biggest digit in a number
        System.out.println("enter number to find biggest digit");
        int num = sc.nextInt();
        int biggest = 0;
        while (num != 0){
            int a=num%10;
            if (a>biggest){
                biggest=a;
            }   
            num=num/10;
        }
        System.out.println("biggest digit: " + biggest);
        
    sc.close();
    }
}
