package com.kce.food.dto;

import jakarta.persistence.*;


@Entity
@Table(name = "coupons")
public class Coupon {

    @Id
    private String code;

    private Integer discountPercentage;
   

    public Integer getDiscountPercentage() { return discountPercentage; }
    public void setDiscountPercentage(Integer discountPercentage) { this.discountPercentage = discountPercentage; }
}