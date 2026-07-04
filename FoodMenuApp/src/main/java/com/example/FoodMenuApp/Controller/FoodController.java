package com.example.FoodMenuApp.Controller;

import com.example.FoodMenuApp.Model.Food;
import com.example.FoodMenuApp.Service.FoodService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class FoodController {
    private final FoodService service;
    @GetMapping("/")
    public String home(Model model){
        model.addAttribute("foods",service.getAllFoods());
        return "index";
    }
    @GetMapping("/add")
    public String addFood(Model model){
        model.addAttribute("food",new Food());
        return "addFood";
    }
    @PostMapping("/save")
    public String saveFood(@ModelAttribute Food food){
        service.saveFood(food);
        return "redirect:/";
    }
    @GetMapping("/edit/{id}")
    public String editFood(@PathVariable Long id,Model model){
        model.addAttribute("food",service.getFoodById(id));
        return "addFood";
    }
    @GetMapping("/delete/{id}")
    public String deleteFood(@PathVariable Long id){
        service.deleteFoodById(id);
        return "redirect:/";
    }
    @GetMapping("/view/{id}")
    public String viewFood(@PathVariable Long id,Model model){
        model.addAttribute("food",service.getFoodById(id));
        return "viewFood";
    }
    //search
    @GetMapping("/search")
    public String searchFood(@RequestParam("Keyword") String keyword,Model model){
        List<Food> foods=service.searchFood(keyword);
        model.addAttribute("foods",foods);
        return "index";
    }
    //filter by category
    @GetMapping("/category")
    public String filterCategory(@RequestParam("category") String category,Model model) {
        model.addAttribute("foods", service.getFoodByCategory(category));
        return "index";
    }
    //Available food
    @GetMapping("/available")
    public String availableFood(Model model){
        model.addAttribute("foods",service.getAvailableFoods());
        return "index";
    }
    //Today's Special
    @GetMapping("/special")
    public String specialFood(Model model){
        model.addAttribute("foods",service.getAllFoods());
        return "index";
    }
    // Sort Price Low → High
    @GetMapping("/sort/asc")
    public String sortAsc(Model model) {
        model.addAttribute("foods", service.sortPriceLowToHigh());
        return "index";
    }
    // Sort Price High → Low
    @GetMapping("/sort/desc")
    public String sortDesc(Model model) {
        model.addAttribute("foods", service.sortPriceHighToLow());
        return "index";
    }
}