import java.util.Scanner;

public class Bank {
    public static void main(String[] args) {
        System.out.println("welcome to BOB");
    
    System.out.println("what do you want to do? 1. Deposit 2. Withdraw 3. Check balance 4. Create FD");

    Scanner sc = new Scanner(System.in);
    int choice = sc.nextInt();
    int balance = 2000;
    
    switch (choice) {
        case 1:
            System.out.println("Enter amount to deposit Deposit");
            int amount = sc.nextInt();
            balance = balance + amount;
            System.out.println("Amount deposited successfully");
            System.out.println("Your balance is: " + balance);
            break;
        case 2:
            System.out.println("enter amount to withdraw");
            amount = sc.nextInt();
            if (amount <= balance) {
                balance = balance - amount;
                System.out.println("Amount withdrawn successfully");
                System.out.println("Your balance is: " + balance);
            } else {
                System.out.println("Insufficient balance");
            }
            break;
        case 3:
            System.out.println("Check balance");
            System.out.println("Your balance is: " + balance);
            break;
        case 4:
            System.out.println("Create FD");
            System.out.println("Enter years to create FD");
            int years = sc.nextInt();
            System.out.println("Enter amount to create FD");
            amount = sc.nextInt();
                double interestAmount = (amount * years * 7)/100;
                double finalAmount = amount + interestAmount;
                System.out.println("amount after " + years + " years: " + finalAmount);
            
            break;

        default:
            System.out.println("Invalid choice");
            break;

    }
    sc.close();
}
}