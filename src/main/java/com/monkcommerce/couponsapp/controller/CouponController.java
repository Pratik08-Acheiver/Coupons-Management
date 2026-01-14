package com.monkcommerce.couponsapp.controller;

import lombok.RequiredArgsConstructor;
import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.Coupon;
import org.springframework.web.bind.annotation.*;
import com.monkcommerce.couponsapp.service.CouponApplyService;
import com.monkcommerce.couponsapp.service.CouponService;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;
    private final CouponApplyService applyService;

    @PostMapping()
    public Coupon create(@RequestBody Coupon coupon) {
        return couponService.create(coupon);
    }

    @GetMapping
    public List<Coupon> getAll() {
        return couponService.getAll();
    }

    @PostMapping("/apply/{id}")
    public Map<String, Object> apply(
            @PathVariable Long id,
            @RequestBody Cart cart) {

        Coupon coupon = couponService.getById(id);
        double discount = applyService.apply(coupon, cart);

        double total = cart.getItems().stream()
                .mapToDouble(i -> i.getPrice() * i.getQuantity())
                .sum();

        return Map.of(
                "total_price", total,
                "total_discount", discount,
                "final_price", total - discount,
                "cart", cart
        );
    }
}