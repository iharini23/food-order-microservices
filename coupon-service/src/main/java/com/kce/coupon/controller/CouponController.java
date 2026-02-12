package com.kce.coupon.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.kce.coupon.entity.Coupon;
import com.kce.coupon.service.CouponService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/coupons")
@Tag(name = "Coupon Menu", description = "Coupon CRUD Operations")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @GetMapping("/{code}")
    @Operation(summary = "Get coupon by code")
    public ResponseEntity<Coupon> getCoupon(@PathVariable String code) {
    
        return ResponseEntity.ok(couponService.getCouponByCode(code));
    }

    @GetMapping
    public ResponseEntity<List<Coupon>> getAllCoupons() {
        return ResponseEntity.ok(couponService.getAllCoupons());
    }

    @PostMapping
    public ResponseEntity<Coupon> createCoupon(@RequestBody Coupon coupon) {
        return new ResponseEntity<>(couponService.saveCoupon(coupon), HttpStatus.CREATED);
    }

    @DeleteMapping("/{code}")
    public ResponseEntity<Coupon> deleteCoupon(@PathVariable String code) {
        return ResponseEntity.ok(couponService.deleteCoupon(code));
    }
}