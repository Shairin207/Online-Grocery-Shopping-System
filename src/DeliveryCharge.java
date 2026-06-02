public class DeliveryCharge {

    public static double addDeliveryCharge(double total) {

        double deliveryCharge;

        if(total < 1000) {
            deliveryCharge = 60;
        }
        else {
            deliveryCharge = 0;
        }

        System.out.println("Delivery Charge: BDT " +
                           deliveryCharge);

        return total + deliveryCharge;
    }
}