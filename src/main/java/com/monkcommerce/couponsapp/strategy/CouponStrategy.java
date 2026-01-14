package com.monkcommerce.couponsapp.strategy;

import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.Coupon;

public interface CouponStrategy {
    double calculateDiscount(Coupon coupon, Cart cart);
    void applyCoupon(Coupon coupon, Cart cart);
}

