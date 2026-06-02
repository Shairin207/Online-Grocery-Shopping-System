public class Customer {

    private String name;
    private String phone;

    public Customer(String name, String phone) {
        this.name = name;
        this.phone = phone;
    }

    public void displayCustomer() {
        System.out.println("Customer: " + name);
        System.out.println("Phone: " + phone);
    }
}