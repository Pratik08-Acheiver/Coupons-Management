package com.monkcommerce.couponsapp.service;

import lombok.RequiredArgsConstructor;
import com.monkcommerce.couponsapp.model.Coupon;
import org.springframework.stereotype.Service;
import com.monkcommerce.couponsapp.repository.CouponRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CouponService {

    private final CouponRepository repository;

    public Coupon create(Coupon coupon) {
        coupon.setActive(true);
        return repository.save(coupon);
    }

    public List<Coupon> getAll() {
        return repository.findAll();
    }

    public Coupon getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Coupon not found"));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
