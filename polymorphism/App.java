package polymorphism;

public class App {
        public static void main(String[] args) {
        FoodOrder1 cust1 = new FoodOrder1();

        String items[] = { "Chips", "icecream", "Fries" };

        int quantity[] = { 2, 4, 1 };

        cust1.Order(items, quantity);

    }
}


