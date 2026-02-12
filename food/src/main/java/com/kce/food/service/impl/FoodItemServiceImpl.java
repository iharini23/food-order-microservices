package com.kce.food.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import com.kce.food.entity.FoodItem;
import com.kce.food.repository.FoodItemRepository;
import com.kce.food.service.FoodItemService;
import com.kce.food.utils.FoodItemNotFoundException;

@Service
public class FoodItemServiceImpl implements FoodItemService {

    private final FoodItemRepository foodItemRepository;

    public FoodItemServiceImpl(FoodItemRepository foodItemRepository) {
        this.foodItemRepository = foodItemRepository;
    }

    @Override
    public List<FoodItem> listAllFoods() {
        return foodItemRepository.findAll();
    }

    @Override
    public FoodItem getFoodById(Long id) {
        return foodItemRepository.findById(id)
                .orElseThrow(() -> new FoodItemNotFoundException(id));
    }

    @Override
    public FoodItem addFoodItem(FoodItem foodItem) {
        return foodItemRepository.save(foodItem);
    }

    @Override
    public FoodItem updateFoodById(FoodItem foodItem, Long id) {
        FoodItem existingFood = foodItemRepository.findById(id)
                .orElseThrow(() -> new FoodItemNotFoundException(id));

        existingFood.setName(foodItem.getName());
        existingFood.setCategory(foodItem.getCategory());
        existingFood.setPrice(foodItem.getPrice());
        existingFood.setAvailable(foodItem.getAvailable());

        return foodItemRepository.save(existingFood);
    }

    @Override
    public FoodItem deleteFoodById(Long id) {
        FoodItem foodItem = foodItemRepository.findById(id)
                .orElseThrow(() -> new FoodItemNotFoundException(id));

        foodItemRepository.delete(foodItem);
        return foodItem;
    }

    @Override
    public FoodItem findByNameAndCategory(String name, String category) {
        return foodItemRepository.findByNameAndCategory(name, category);
    }
}