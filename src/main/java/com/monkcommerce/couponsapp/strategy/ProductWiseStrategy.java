package com.monkcommerce.couponsapp.strategy;

import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.Coupon;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

@Component
public class ProductWiseStrategy implements CouponStrategy {

    @Override
    public double calculateDiscount(Coupon coupon, Cart cart) {
        JSONObject json = new JSONObject(coupon.getDetails());
        long productId = json.getLong("product_id");
        double discount = json.getDouble("discount");

        return cart.getItems().stream()
                .filter(i -> i.getProductId() == productId)
                .mapToDouble(i -> i.getPrice() * i.getQuantity() * discount / 100)
                .sum();
    }

    @Override
    public void applyCoupon(Coupon coupon, Cart cart) {
        JSONObject json = new JSONObject(coupon.getDetails());
        long productId = json.getLong("product_id");
        double discount = json.getDouble("discount");

        cart.getItems().forEach(i -> {
            if (i.getProductId() == productId) {
                i.setTotalDiscount(i.getPrice() * i.getQuantity() * discount / 100);
            }
        });
    }
}
