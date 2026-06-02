import java.util.Scanner;

public class Payment {

    public void processPayment(double totalAmount) {

        Scanner sc = new Scanner(System.in);

        System.out.println("\n========== PAYMENT ==========");
        System.out.println("Total Bill: BDT " + totalAmount);

        System.out.println("\nSelect Payment Method");
        System.out.println("1. Cash On Delivery");
        System.out.println("2. Credit/Debit Card");
        System.out.println("3. Mobile Banking");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        switch(choice) {

            case 1:
                System.out.println("\nCash On Delivery Selected.");
                System.out.println("Your order has been confirmed.");
                break;

            case 2:
                cardPayment(totalAmount);
                break;

            case 3:
                mobileBanking(totalAmount);
                break;

            default:
                System.out.println("Invalid Payment Option!");
        }
    }

    private void cardPayment(double totalAmount) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Card Number: ");
        String cardNumber = sc.nextLine();

        System.out.print("Enter Card PIN: ");
        String pin = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if(amount == totalAmount) {

            System.out.println("\nPayment Successful!");
            System.out.println("Card Number: ****"
                    + cardNumber.substring(cardNumber.length()-4));

            System.out.println("Order Confirmed.");

        } else {

            System.out.println("Payment Failed!");
            System.out.println("Amount does not match bill.");
        }
    }

    private void mobileBanking(double totalAmount) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Mobile Number: ");
        String mobile = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        System.out.print("Enter Amount: ");
        double amount = sc.nextDouble();

        if(amount == totalAmount) {

            System.out.println("\nPayment Successful!");
            System.out.println("Mobile Number: " + mobile);
            System.out.println("Order Confirmed.");

        } else {

            System.out.println("Payment Failed!");
            System.out.println("Amount does not match bill.");
        }
    }
}