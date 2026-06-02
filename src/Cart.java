import java.util.ArrayList;

public class Cart {

    private ArrayList<Product> cartItems = new ArrayList<>();

    public void addProduct(Product p) {
        cartItems.add(p);
        System.out.println(p.getName() + " added to cart.");
    }

    public void removeProduct(int index) {

        if(index >= 0 && index < cartItems.size()) {
            System.out.println(cartItems.get(index).getName()
                    + " removed from cart.");
            cartItems.remove(index);
        }
        else {
            System.out.println("Invalid item.");
        }
    }

    public double calculateTotal() {

        double total = 0;

        for(Product p : cartItems) {
            total += p.getPrice();
        }

        return total;
    }

    public void showCart() {

        if(cartItems.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\nItems in Cart:");

        for(int i=0; i<cartItems.size(); i++) {
            Product p = cartItems.get(i);

            System.out.println(
                    (i+1) + ". "
                    + p.getName()
                    + " - BDT "
                    + p.getPrice()
            );
        }

        System.out.println("Total = BDT " + calculateTotal());
    }
}