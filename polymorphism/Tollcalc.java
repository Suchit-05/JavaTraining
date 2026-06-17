package polymorphism;
import java.util.Scanner;
public class Tollcalc {
    
    void Calctoll(String type) {
        System.out.println("Vehicle type: " + type);
    }

    public static void main(String[] args) {
        toll t1 = new toll();
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter vehicle type (car/bus/truck): ");
        String vehicleType = sc.nextLine();
        t1.Calctoll(vehicleType);
    }
}
