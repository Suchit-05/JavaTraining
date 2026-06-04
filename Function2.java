import java.util.Scanner;
public class Function2 {


    static boolean isPrime(int num) {
        for (int i = 2; i < num; i++){
            if (num % i == 0){
                return false;
            }
        }
        return true;
    }
    
    
    public static void main(String[] args) {
        //1 to n prime numbers using functions 
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number to find prime numbers up to that number");
        int n = sc.nextInt();
        for (int i = 2; i <= n; i++){
            if (isPrime(i)){
                System.out.print(i+" ");
            }
        }
        
        sc.close();
    }


}
