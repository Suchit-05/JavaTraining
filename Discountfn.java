import java.util.Scanner;
public class Discountfn {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the total bill amount");
        int billAmount = sc.nextInt();
        System.out.println("discounted bill amount: " + bill(billAmount));
        
    sc.close();
    }
    static int bill(int billAmount){
        if (billAmount > 5000){
            return (int)(billAmount * 0.75);
        } else if (billAmount > 2000){
            return (int)(billAmount * 0.80);
        } else if (billAmount > 1000){
            return (int)(billAmount * 0.90);
        } else {
            return billAmount;
        }

    }
}
