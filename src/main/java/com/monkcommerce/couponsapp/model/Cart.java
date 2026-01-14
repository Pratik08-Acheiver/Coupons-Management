package com.monkcommerce.couponsapp.model;

import lombok.*;
import java.util.List;

@Getter
@Setter
public class Cart {
    private List<CartItem> items;
}

