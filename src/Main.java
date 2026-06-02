import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        GroceryStore store = new GroceryStore();
        Cart cart = new Cart();

        System.out.println("====================================");
        System.out.println(" ONLINE GROCERY SHOPPING SYSTEM ");
        System.out.println("====================================");

        // Customer Registration
        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Phone Number: ");
        String phone = sc.nextLine();

        Customer customer = new Customer(name, phone);

        int choice;

        do {

            System.out.println("1. View Products");
            System.out.println("2. Add Product To Cart");
            System.out.println("3. View Cart");
            System.out.println("4. Remove Product From Cart");
            System.out.println("5. Checkout");
            System.out.println("6. View Order History");
            System.out.println("7. Admin Panel");
            System.out.println("8. Exit");

            try {

                choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        store.showProducts();
                        break;

                    case 2:

                        store.showProducts();

                        System.out.print("\nEnter Product ID: ");
                        int productId = sc.nextInt();

                        Product selectedProduct =
                                store.getProduct(productId);

                        if (selectedProduct != null) {

                            if (selectedProduct.getStock() > 0) {

                                cart.addProduct(selectedProduct);

                                selectedProduct.reduceStock(1);

                            } else {

                                System.out.println(
                                        "Sorry! Product Out Of Stock.");
                            }

                        } else {

                            System.out.println(
                                    "Invalid Product ID.");
                        }

                        break;

                    case 3:

                        cart.showCart();

                        break;

                    case 4:

                        cart.showCart();

                        System.out.print(
                                "Enter Item Number To Remove: ");

                        int removeIndex = sc.nextInt();

                        cart.removeProduct(removeIndex - 1);

                        break;

                        case 5:

                        System.out.println(
                                "\n========= CHECKOUT =========");
                    
                        customer.displayCustomer();
                    
                        cart.showCart();
                    
                        double total = cart.calculateTotal();
                    
                        if (total == 0) {
                    
                            System.out.println("Cart is empty.");
                            break;
                        }
                    
                        System.out.println("Current Total: BDT " + total);
                    
                        System.out.print("Enter Coupon Code (or NONE): ");
                        String couponCode = sc.next();
                    
                        if (!couponCode.equalsIgnoreCase("NONE")) {
                    
                            total = Coupon.applyCoupon(
                                    couponCode,
                                    total);
                        }
                    
                        total = DeliveryCharge.addDeliveryCharge(total);
                    
                        System.out.println(
                                "Final Total: BDT " + total);
                    
                        Payment payment = new Payment();
                    
                        payment.processPayment(total);
                    
                        System.out.println(
                                "\nThank You For Shopping With Us!");
                    
                        break;

                    case 6:

                        System.out.println(
                                "\nThank You! Visit Again.");

                        break;

                    default:

                        System.out.println(
                                "Invalid Choice.");
                }

            } catch (Exception e) {

                System.out.println(
                        "Invalid Input! Please enter numbers only.");

                sc.nextLine();
                choice = 0;
            }

        } while (choice != 8);

        sc.close();
    }
}