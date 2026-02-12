package com.kce.coupon.utils;

public class CouponItemNotFoundException extends RuntimeException {

    public CouponItemNotFoundException(String code) {
        super("Coupon not found with code: " + code);
    }
}