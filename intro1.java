import java.util.Scanner;

public class intro1 {
    public static void main(String[] args) {
        System.out.println("1. Circle 2. Square 3. Rectangle");
    
        Scanner sc = new Scanner(System.in);
        int choice = sc.nextInt();

        switch (choice) {
            case 1:
                System.out.println("circle");
                break;
            case 2:
                System.out.println("square");
                break;
            case 3:
                System.out.println("rectangle");
                break;
        
            default:
                System.out.println("Invalid choice");
                break;

        }
        sc.close();
    }    
}
