package com.restaurant.bai2.service;

import com.restaurant.bai2.views.Dish;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class DishService {

    public List<Dish> getAllDishes() {
        List<Dish> dishes = new ArrayList<>();
        dishes.add(new Dish(1, "Phở bò", 45000, true));
        dishes.add(new Dish(2, "Bún chả", 50000, true));
        dishes.add(new Dish(3, "Nem rán", 30000, false));
        dishes.add(new Dish(4, "Gỏi cuốn", 25000, true));
        return dishes;
    }
}