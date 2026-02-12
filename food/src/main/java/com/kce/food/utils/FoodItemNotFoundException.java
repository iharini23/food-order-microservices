package com.kce.food.utils;

public class FoodItemNotFoundException extends RuntimeException {

    public FoodItemNotFoundException(String message) {
        super(message);
    }

    public FoodItemNotFoundException(Long id) {
        super("Food item not found with id: " + id);
    }
}