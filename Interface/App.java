package Interface;

public class App {
    public static void main(String[] args) {
        // RestrauntService service = new RestrauntService();

        System.out.println(Restraunt.Restrauntype);

        Restraunt order = new Dominos("Veggie Pizza");

        order.acceptOrder("Shlok");

        order.PrepareFood();

        order.DeliverFood();

    }
}
