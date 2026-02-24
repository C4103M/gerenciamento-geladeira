package com.geladeira.Fridge.controller;

import com.geladeira.Fridge.model.Food;
import com.geladeira.Fridge.service.FoodService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodController {
    // Injeção de dependências
    private final FoodService foodService;

    public FoodController(FoodService foodService) {
        this.foodService = foodService;
    }

    @GetMapping
    public List<Food> getAll(){ return this.foodService.getAll(); }

    @PostMapping
    public Food create(@RequestBody Food food) { return foodService.save(food); }

    @DeleteMapping("/{id}")
    public void delete( @PathVariable Long id) {foodService.delete(id);}
}
