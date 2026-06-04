import java.util.Scanner;
public class taxifn {
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the type of taxi (bike, car, rental)");
        String taxiType = sc.nextLine();
        System.out.println("enter the distance in kms");
        int kms = sc.nextInt();
        System.out.println(taxi(taxiType, kms));

        sc.close();
    }
    static String taxi (String taxiType, int kms){
        Scanner sc = new Scanner(System.in);
        if (taxiType.equals("bike")){
            return "bill amount: " + (kms * 10);
        } else if (taxiType.equals("car")){
            return "bill amount: " + (kms * 25);
        } else if (taxiType.equals("rental")){
            System.out.println("enter the time in hours");
            int time = sc.nextInt();
            if (time == 1){
                return "bill amount: " + (time * 25);
            } else if (time == 2){
                return "bill amount: " + (time * 30);
            } else {
                return "bill amount: " + (time * 40);
            }
        } else {
            return "invalid taxi type";
        }
        
    }
    
}

