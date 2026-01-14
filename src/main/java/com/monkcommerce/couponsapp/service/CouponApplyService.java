package com.monkcommerce.couponsapp.service;

import lombok.RequiredArgsConstructor;
import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.Coupon;
import com.monkcommerce.couponsapp.model.CouponType;
import org.springframework.stereotype.Service;
import com.monkcommerce.couponsapp.strategy.BxGyStrategy;
import com.monkcommerce.couponsapp.strategy.CartWiseStrategy;
import com.monkcommerce.couponsapp.strategy.CouponStrategy;
import com.monkcommerce.couponsapp.strategy.ProductWiseStrategy;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class CouponApplyService {

    private final CartWiseStrategy cartWise;
    private final ProductWiseStrategy productWise;
    private final BxGyStrategy bxgy;

    public double apply(Coupon coupon, Cart cart) {

        if (!coupon.isActive() ||
                (coupon.getExpiryDate() != null &&
                        coupon.getExpiryDate().isBefore(LocalDate.now()))) {
            throw new RuntimeException("Coupon not valid");
        }

        return getStrategy(coupon.getType()).calculateDiscount(coupon, cart);
    }

    private CouponStrategy getStrategy(CouponType type) {
        return switch (type) {
            case CART_WISE -> cartWise;
            case PRODUCT_WISE -> productWise;
            case BXGY -> bxgy;
        };
    }
}
