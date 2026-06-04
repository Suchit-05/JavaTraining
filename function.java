import java.util.Scanner;
public class function {
    public static void main(String[] args) {
        //bank functions like withdraw, deposit, balance enquiry using functions and switch case 
        Scanner sc = new Scanner(System.in); 
        int balance = 0;
        System.out.println("welcome to the bank");
        int choice = 0;
        while (choice != 4){
            System.out.println("enter 1 for withdraw, 2 for deposit, 3 for balance enquiry");
             choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("withdraw function");
                System.out.println("enter amount to withdraw");
                int amount = sc.nextInt();
                withdraw(amount, balance);
                break;
            case 2:
                System.out.println("deposit function");
                System.out.println("enter amount to deposit");
         amount = sc.nextInt();
                deposit(amount, balance);
                break;
            case 3:
                System.out.println("balance enquiry function");
                balanceEnquiry(balance);
                break;
            case 4:
                System.out.println("exit");
                break;
            default:
                System.out.println("invalid choice");
                break;
        }
    }

sc.close();
    }

    public static void withdraw(int amount, int balance) {
        
         if (amount > balance){
            System.out.println("insufficient balance");
        } else {
            balance = balance - amount;
            System.out.println("withdraw successful");
        }
    }

    public static void deposit(int amount, int balance) {
        
        balance = balance + amount;
        System.out.println("deposit successful");
    }


    public static void balanceEnquiry(int balance) {
        System.out.println("balance enquiry function");
        System.out.println("your balance is: " + balance);
    }
    
    
}
