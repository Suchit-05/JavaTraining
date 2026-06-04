//food charges distance 10 20 30 40 charges according to distance per km free 2 3 5 apply cuppon apply gst calculate food + delivery charges
import java.util.Scanner;
public class Food {
    public static void main(String[] args) {
        System.out.println("welcome to food delivery app");
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the food item (pizza, burger, pasta)");
        String foodItem = sc.next();
        System.out.println("enter the distance in kms");
        int distance = sc.nextInt();
        System.out.println("enter the coupon code");
        String couponCode = sc.next();
        finalBill(foodItem, distance, couponCode);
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


    static double deliveryCharges(int distance){
        if (distance <= 10){
            return 0;
        } else if (distance <= 20){
            return 2*distance;
        } else if (distance <= 30){
            return 3*distance;
        } else {
            return 5*distance;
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

        static void finalBill(String foodItem, int distance, String couponCode){
            int foodBill = getFoodBill(foodItem);
            double delivery = deliveryCharges(distance);
            double total = totalBill(foodBill, delivery);
            double gstTotal = applyGST(total);
            double finalAmount = applyCoupon(gstTotal, couponCode);
            System.out.println("final bill amount: " + finalAmount);
        }
        
}
