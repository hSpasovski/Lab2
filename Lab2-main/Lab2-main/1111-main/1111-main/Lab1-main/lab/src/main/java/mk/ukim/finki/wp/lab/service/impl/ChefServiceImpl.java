package mk.ukim.finki.wp.lab.service.impl;

import mk.ukim.finki.wp.lab.bootstrap.DataHolder;
import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;
import mk.ukim.finki.wp.lab.repository.ChefRepository;
import mk.ukim.finki.wp.lab.repository.DishRepository;
import mk.ukim.finki.wp.lab.service.ChefService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChefServiceImpl implements ChefService {

    private final ChefRepository chefRepository;
    private final DishRepository dishRepository;

    public ChefServiceImpl(ChefRepository chefRepository, DishRepository dishRepository) {
        this.chefRepository = chefRepository;
        this.dishRepository = dishRepository;
    }

    @Override
    public List<Chef> listChefs() {
        return chefRepository.findAll();
    }

    @Override
    public Chef findById(Long id) {
        return chefRepository.findById(id).orElse(null);
    }

    @Override
    public Chef addDishToChef(Long chefId, String dishId) {
        Chef chef = findById(chefId);
        Dish dish = dishRepository.findByDishId(dishId);
        if (chef != null && dish != null) {
            chef.getDishes().add(dish);
            return chefRepository.save(chef);
        }
        return null;
    }
    public Chef save(Chef chef) {
        return chefRepository.save(chef);
    }
    @Override
    public Chef removeDishFromChef(Long chefId, String dishId) {
        Chef chef = findById(chefId);
        if (chef != null) {
            chef.getDishes().removeIf(d -> d.getDishId().equals(dishId));
            return chefRepository.save(chef);
        }
        return null;
    }

    @Override
    public void removeDishFromAllChefsByDishId(String dishId) {
        chefRepository.findAll().forEach(chef -> {
            boolean changed = chef.getDishes().removeIf(d -> d.getDishId().equals(dishId));
            if (changed) {
                chefRepository.save(chef);
            }
        });
    }
    @Override
    public Chef create(String firstName, String lastName, String bio) {
        Chef chef = new Chef(
                DataHolder.chefs.stream().mapToLong(Chef::getId).max().orElse(0L) + 1,
                firstName, lastName, bio
        );
        return chefRepository.save(chef);
    }

    @Override
    public Chef update(Long id, String firstName, String lastName, String bio) {
        Chef chef = findById(id);
        if (chef != null) {
            chef.setFirstName(firstName);
            chef.setLastName(lastName);
            chef.setBio(bio);
            return chefRepository.save(chef);
        }
        return null;
    }

    @Override
    public void delete(Long id) {
        chefRepository.findById(id).ifPresent(chef -> {
            // пред бришење, да се отстрани асоцијацијата со јадењата
            chef.getDishes().clear();
            chefRepository.save(chef);
            DataHolder.chefs.remove(chef);
        });
    }

}
