package org.codedifferently;

public class Coupon {
    public double applyCoupon(String coupon, double total) {
        if (coupon.equalsIgnoreCase("SAVE50")) {
            return total * 0.5;
        }
        return total;
    }

}
