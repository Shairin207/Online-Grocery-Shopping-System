public class Order {

    private int orderId;
    private double amount;

    public Order(
            int orderId,
            double amount) {

        this.orderId = orderId;
        this.amount = amount;
    }

    public void display() {

        System.out.println(
            "Order ID: "
            + orderId
            + " Total: BDT "
            + amount);
    }
}