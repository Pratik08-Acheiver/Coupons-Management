package com.monkcommerce.couponsapp.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Long productId;
    private int quantity;
    private double price;
    private double totalDiscount;
}
