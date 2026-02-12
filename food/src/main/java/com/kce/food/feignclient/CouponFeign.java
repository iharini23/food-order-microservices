package com.kce.food.feignclient;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.kce.food.dto.Coupon;

@FeignClient("COUPON-SERVICE")
public interface CouponFeign {

	@GetMapping("/coupons/{code}")
	public ResponseEntity<Coupon> getCoupon(@PathVariable String code);

}