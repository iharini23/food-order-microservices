package com.kce.food.service;

import java.util.List;

import com.kce.food.entity.FoodItem;


public interface FoodItemService {

	List<FoodItem> listAllFoods();
	
	FoodItem getFoodById(Long id);
	
	FoodItem addFoodItem(FoodItem foodItem);
	
	FoodItem updateFoodById(FoodItem foodItem,Long id);
	
	FoodItem deleteFoodById(Long id);
	
	FoodItem findByNameAndCategory(String name, String category);
	
}