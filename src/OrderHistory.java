import java.util.ArrayList;

public class OrderHistory {

    private ArrayList<Order> orders =
            new ArrayList<>();

    public void addOrder(
            Order order) {

        orders.add(order);
    }

    public void showOrders() {

        System.out.println(
                "\n===== ORDER HISTORY =====");

        for(Order o : orders) {
            o.display();
        }
    }
}