package Interface;

public class Dominos implements Restraunt {

    String FoodItem;

    Dominos(String FoodItem) {
        this.FoodItem = FoodItem;
    }

    @Override
    public void acceptOrder(String CustomerName) {
        System.out.println("Hello " + CustomerName + " your order is accepted!!");
    }

    @Override
    public void PrepareFood() {
        System.out.println("Preparing your pizza with extra cheese and toppings");
        System.out.println("Free garlic bread");
    }

    @Override
    public void DeliverFood() {
        System.out.println("We will deliver your food by bike in 30 mins");
    }
    
}
