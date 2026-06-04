import java.util.Scanner;
import java.lang.Math;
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
        // System.out.println("enter number to find biggest digit");
        // int num = sc.nextInt();
        // int biggest = 0;
        // while (num != 0){
        //     int a=num%10;
        //     if (a>biggest){
        //         biggest=a;
        //     }   
        //     num=num/10;
        // }
        // System.out.println("biggest digit: " + biggest);
        


        //fibonacci series
        // System.out.println("enter length of fibonacci series");
        // int n = sc.nextInt();
        // int a=0;
        // int b=1;
        // System.err.print("fibonacci series: ");
        // for (int i = 0; i < n; i++) {
        //     int c=a+b;
        //     a=b;
        //     b=c;
            
        // System.err.print(" "+ c +" ");
        // }
        

        //armstrong number
        System.out.println("enter number to check armstrong or not");
        int arm=sc.nextInt();
        int num=arm;
        
        int count = 0;
         while (arm > 0){
             arm = arm / 10;
             count++;
        }
        num=arm;
         double sum = 0;
         while (num > 0){
             int rem = num % 10;
             sum = sum + Math.pow(rem, count);
             num = num / 10;
         }

         if (sum == num){
             System.out.println("armstrong number");
         } else {
             System.out.println("not an armstrong number");
         }

    sc.close();
    }
}
