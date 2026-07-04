package com.example.FoodMenuApp.Repository;

import com.example.FoodMenuApp.Model.Food;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.*;

public interface FoodRepository extends JpaRepository<Food,Long> {

    //Search by food name
    List<Food> findByNameContainingIgnoreCase(String name);

    //filter by category
    List<Food> findByCategoryContainingIgnoreCase(String category);

    //Available foods
    List<Food> findByAvailableTrue();

    // Today's special foods
    List<Food> findBySpecialTrue();

    //sort by price
    List<Food> findAllByOrderByPriceAsc();
    List<Food> findAllByOrderByPriceDesc();

}
