package com.kce.coupon.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.kce.coupon.entity.Coupon;

public interface CouponRepository extends JpaRepository<Coupon, String> {
}
