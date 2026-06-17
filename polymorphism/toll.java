package polymorphism;


public class toll extends Tollcalc {
    void Calctoll(String type) {
            int amt = 0;

        if (type.equalsIgnoreCase("car")) {
            amt = 50;
        } else if (type.equalsIgnoreCase("bus")) {
            amt = 100;
        } else if (type.equalsIgnoreCase("truck")) {
            amt = 150;
        } else {
            System.out.println("Invalid vehicle type");
            return;
        }
        System.out.println("Vehicle type: " + type);
        System.out.println("Toll amount: " + amt);

    }
}