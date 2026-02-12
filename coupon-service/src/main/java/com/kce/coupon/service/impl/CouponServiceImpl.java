package com.kce.coupon.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.stereotype.Service;

import com.kce.coupon.entity.Coupon;
import com.kce.coupon.repository.CouponRepository;
import com.kce.coupon.service.CouponService;
import com.kce.coupon.utils.CouponItemNotFoundException;

@Service
public class CouponServiceImpl implements CouponService {

    private final CouponRepository couponRepository;

    public CouponServiceImpl(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    @Override
    public Coupon saveCoupon(Coupon coupon) {
        return couponRepository.save(coupon);
    }

    @Override
    public Coupon getCouponByCode(String code) {
        return couponRepository.findById(code)
                .orElseThrow(() -> new CouponItemNotFoundException(code));
    }

    @Override
    public List<Coupon> getAllCoupons() {
        return couponRepository.findAll();
    }

    @Override
    public boolean validateCoupon(String code, double orderAmount) {
        Coupon coupon = couponRepository.findById(code)
                .orElseThrow(() -> new CouponItemNotFoundException(code));

        return coupon.getActive()
                && coupon.getExpiryDate().isAfter(LocalDate.now())
                && orderAmount >= coupon.getMinOrderAmount();
    }

    @Override
    public Coupon deleteCoupon(String code) {
        Coupon coupon = couponRepository.findById(code)
                .orElseThrow(() -> new CouponItemNotFoundException(code));

        couponRepository.delete(coupon);
        return coupon;
    }
}