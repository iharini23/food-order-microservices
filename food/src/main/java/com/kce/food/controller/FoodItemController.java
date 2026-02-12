package com.kce.food.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kce.food.dto.Coupon;
import com.kce.food.entity.FoodItem;
import com.kce.food.feignclient.CouponFeign;
import com.kce.food.service.FoodItemService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "FoodItemController", description = "Food Service CRUD Operations")
@RequestMapping("/foods")
public class FoodItemController {
	
	private final FoodItemService foodItemService;
	
	@Autowired
	private CouponFeign couponFeign;
	
	public FoodItemController(FoodItemService foodItemService) {
		this.foodItemService=foodItemService;
	}
	
	@GetMapping
	public ResponseEntity<List<FoodItem>> listAllFoods(){
		List<FoodItem> foodItems = foodItemService.listAllFoods();
		return new ResponseEntity<List<FoodItem>>(foodItems, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<FoodItem> getFoodById(@PathVariable Long id) {
		FoodItem foodItem = foodItemService.getFoodById(id);	
		return new ResponseEntity<FoodItem>(foodItem, HttpStatus.OK);
	}
	
	@PostMapping
	public ResponseEntity<FoodItem> addFoodItem(@RequestBody FoodItem foodItem) {
		FoodItem _foodItem = foodItemService.addFoodItem(foodItem);
		return new ResponseEntity<FoodItem>(_foodItem, HttpStatus.OK);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<FoodItem> updateFoodById(@RequestBody FoodItem foodItem,@PathVariable Long id) {
		FoodItem _foodItem = foodItemService.updateFoodById(foodItem,id);
		return new ResponseEntity<FoodItem>(_foodItem, HttpStatus.OK);
	}
	

	@DeleteMapping("/{id}")
	public ResponseEntity<FoodItem> deleteFoodById(@PathVariable Long id) {
		FoodItem _foodItem = foodItemService.deleteFoodById(id);
		return new ResponseEntity<FoodItem>(_foodItem, HttpStatus.OK);
	}
	
	@GetMapping("{id}/{couponCode}")
	public ResponseEntity<FoodItem> getProductDiscountByCouponCode(@PathVariable Long id,
			@PathVariable String couponCode) {
		Coupon coupon = couponFeign.getCoupon(couponCode).getBody();
		FoodItem foodItem = foodItemService.getFoodById(id);
		double discountedPrice = foodItem.getPrice() - (foodItem.getPrice() * coupon.getDiscountPercentage()/100);
		foodItem.setPrice(discountedPrice);
		return new ResponseEntity<FoodItem>(foodItem, HttpStatus.OK);
	}


}

