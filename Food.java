//food charges distance 10 20 30 40 charges according to distance per km free 2 3 5 apply cuppon apply gst calculate food + delivery charges
import java.util.Scanner;
public class Food {
    public static void main(String[] args) {
        System.out.println("welcome to food delivery app");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the food item (pizza, burger, pasta)");
        String foodItem = sc.next();
        System.out.println("enter the coupon code");
        String couponCode = sc.next();
        finalBill(foodItem, couponCode);
    sc.close();
    }

    static String fooditem(String item){
        if (item.equals("pizza")){
            return "pizza";
        } else if (item.equals("burger")){
            return "burger";
        } else if (item.equals("pasta")){
            return "pasta";
        } else {
            return "invalid food item";
        }
    }

            static int getFoodBill(String foodItem){
            if (foodItem.equals("pizza")){
                return 500;
            } else if (foodItem.equals("burger")){
                return 300;
            } else if (foodItem.equals("pasta")){
                return 400;
            } else {
                return 0;
            }
        }

    static String location (){
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the location (MIT ADT, MIT WPU, MIT COE)");
        String location = sc.nextLine();
        if (location.equals("MIT ADT")){
            return "MIT ADT";
        } else if (location.equals("MIT WPU")){
            return "MIT WPU";
        } else if (location.equals("MIT COE")){
            return "MIT COE";
        } else {
            return "invalid location";
        }
        
    } 
    static double deliveryCharges(String location){
        if (location.equals("MIT WPU")){
            return 0;
        } else if (location.equals("MIT ADT")){
            return 2*10;
        } else if (location.equals("MIT COE")){
            return 3*20;
        } else {
            return 5*40;
        }
    
    }

        static double totalBill(int foodBill, double deliveryCharges){
            double total = foodBill + deliveryCharges;
            return total;
        }
        static double applyGST(double totalBill){
            return totalBill * 1.18;
        }


        static double applyCoupon(double totalBill, String couponCode){
            if (couponCode.equals("DISCOUNT10")){
                return totalBill * 0.90;
            } else if (couponCode.equals("DISCOUNT20")){
                return totalBill * 0.80;
            } else {
                return totalBill;
            }
        }

        static void finalBill(String foodItem, String couponCode){
            int foodBill = getFoodBill(foodItem);
            String location = location();
            double delivery = deliveryCharges(location);
            double total = totalBill(foodBill, delivery);
            double gstTotal = applyGST(total);
            double finalAmount = applyCoupon(gstTotal, couponCode);
            System.out.println("final bill amount: " + finalAmount);
        
        }
        
}
