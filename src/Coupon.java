public class Coupon {

    public static double applyCoupon(String code,
                                     double total) {

        if(code.equalsIgnoreCase("SAVE10")) {

            System.out.println(
                    "10% Discount Applied");

            return total * 0.90;
        }

        if(code.equalsIgnoreCase("SAVE20")) {

            System.out.println(
                    "20% Discount Applied");

            return total * 0.80;
        }

        System.out.println(
                "Invalid Coupon");

        return total;
    }
}