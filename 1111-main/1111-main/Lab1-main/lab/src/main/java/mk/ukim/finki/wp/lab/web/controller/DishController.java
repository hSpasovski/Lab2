package mk.ukim.finki.wp.lab.web.controller;

import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.service.ChefService;
import mk.ukim.finki.wp.lab.service.DishService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/dishes")
public class DishController {

    private final DishService dishService;
    private final ChefService chefService;

    public DishController(DishService dishService, ChefService chefService) {
        this.dishService = dishService;
        this.chefService = chefService;
    }

    @GetMapping
    public String listDishes(Model model) {
        model.addAttribute("dishes", dishService.listDishes());
        return "listDishes";
    }

    // Add new dish form
    @GetMapping("/dish-form")
    public String addDishForm(Model model) {
        // Празен објект за формата
        model.addAttribute("dish", new Dish("", "", "", 0));
        return "dish-form";
    }

    // Edit dish form
    @GetMapping("/dish-form/{id}")
    public String editDishForm(@PathVariable Long id, Model model) {
        Dish dish = dishService.findById(id);
        if (dish == null) {
            return "redirect:/dishes?error=DishNotFound";
        }
        model.addAttribute("dish", dish);
        return "dish-form";
    }

    // Create new dish
    @PostMapping("/add")
    public String createDish(@RequestParam String dishId,
                             @RequestParam String name,
                             @RequestParam String cuisine,
                             @RequestParam int preparationTime) {
        dishService.create(dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    // Update existing dish
    @PostMapping("/edit/{id}")
    public String updateDish(@PathVariable Long id,
                             @RequestParam String dishId,
                             @RequestParam String name,
                             @RequestParam String cuisine,
                             @RequestParam int preparationTime) {
        dishService.update(id, dishId, name, cuisine, preparationTime);
        return "redirect:/dishes";
    }

    // Delete dish
    @PostMapping("/delete/{id}")
    public String deleteDish(@PathVariable Long id) {
        dishService.delete(id);
        return "redirect:/dishes";
    }
}
