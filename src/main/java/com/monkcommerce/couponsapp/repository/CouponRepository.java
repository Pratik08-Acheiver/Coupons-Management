package com.monkcommerce.couponsapp.repository;

import com.monkcommerce.couponsapp.model.Coupon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.*;

@Repository
public interface CouponRepository extends JpaRepository<Coupon, Long> {
    List<Coupon> findByActiveTrue();
}
