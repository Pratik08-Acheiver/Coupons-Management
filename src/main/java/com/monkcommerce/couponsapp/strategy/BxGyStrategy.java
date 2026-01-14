package com.monkcommerce.couponsapp.strategy;

import com.monkcommerce.couponsapp.model.Cart;
import com.monkcommerce.couponsapp.model.CartItem;
import com.monkcommerce.couponsapp.model.Coupon;
import org.json.JSONArray;
import org.json.JSONObject;
import org.springframework.stereotype.Component;

import java.util.Comparator;

@Component
public class BxGyStrategy implements CouponStrategy {

    @Override
    public double calculateDiscount(Coupon coupon, Cart cart) {
        JSONObject json = new JSONObject(coupon.getDetails());

        JSONArray buy = json.getJSONArray("buy_products");
        JSONArray get = json.getJSONArray("get_products");
        int limit = json.getInt("repition_limit");

        int buyCount = count(cart, buy);
        int getCount = count(cart, get);

        int times = Math.min(Math.min(buyCount, getCount), limit);

        return cart.getItems().stream()
                .filter(i -> isGetProduct(i.getProductId(), get))
                .sorted(Comparator.comparingDouble(CartItem::getPrice))
                .limit(times)
                .mapToDouble(CartItem::getPrice)
                .sum();
    }

    private int count(Cart cart, JSONArray rules) {
        int count = 0;
        for (int i = 0; i < rules.length(); i++) {
            JSONObject r = rules.getJSONObject(i);
            long pid = r.getLong("product_id");
            int qty = r.getInt("quantity");

            for (CartItem item : cart.getItems()) {
                if (item.getProductId() == pid) {
                    count += item.getQuantity() / qty;
                }
            }
        }
        return count;
    }

    private boolean isGetProduct(Long pid, JSONArray get) {
        for (int i = 0; i < get.length(); i++) {
            if (get.getJSONObject(i).getLong("product_id") == pid) return true;
        }
        return false;
    }

    @Override
    public void applyCoupon(Coupon coupon, Cart cart) {}
}
