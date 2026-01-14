package com.monkcommerce.couponsapp.strategy;

import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.Coupon;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

@Component
public class CartWiseStrategy implements CouponStrategy {

    @Override
    public double calculateDiscount(Coupon coupon, Cart cart) {
        JSONObject json = new JSONObject(coupon.getDetails());

        double threshold = json.getDouble("threshold");
        double discount = json.getDouble("discount");

        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        return total > threshold ? total * discount / 100 : 0;
    }

    @Override
    public void applyCoupon(Coupon coupon, Cart cart) {}
}
