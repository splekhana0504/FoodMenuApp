package com.example.FoodMenuApp.Service;

import com.example.FoodMenuApp.Model.Food;
import com.example.FoodMenuApp.Repository.FoodRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FoodService {
    private final FoodRepository repository;
    public void saveFood(Food food){
        repository.save(food);
    }
    public List<Food> getAllFoods(){
        return repository.findAll();
    }
    public Food getFoodById(Long id){
        return repository.findById(id).orElse(null);
    }
    public void deleteFoodById(Long id){
        repository.deleteById(id);
    }
    //Search
    public List<Food> searchFood(String keyword){
        return repository.findByNameContainingIgnoreCase(keyword);
    }
    //filter by category
    public List<Food> getFoodByCategory(String category){
        return repository.findByCategoryContainingIgnoreCase(category);
    }
    //available
    public List<Food> getAvailableFoods(){
        return repository.findByAvailableTrue();
    }
    //Today special
    public List<Food> getSpecialFoods(){
        return repository.findBySpecialTrue();
    }
    // Sort By Price Low to High
    public List<Food> sortPriceLowToHigh() {
        return repository.findAllByOrderByPriceAsc();
    }

    // Sort By Price High to Low
    public List<Food> sortPriceHighToLow() {
        return repository.findAllByOrderByPriceDesc();
    }
}
