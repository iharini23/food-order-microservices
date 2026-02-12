package com.kce.coupon.service;

import java.util.List;

import com.kce.coupon.entity.Coupon;

public interface CouponService {

    Coupon saveCoupon(Coupon coupon);

    Coupon getCouponByCode(String code);

    List<Coupon> getAllCoupons();

    boolean validateCoupon(String code, double orderAmount);

    Coupon deleteCoupon(String code);
}