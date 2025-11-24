package mk.ukim.finki.wp.lab.repository;

import mk.ukim.finki.wp.lab.model.Chef;
import mk.ukim.finki.wp.lab.model.Dish;

import java.util.List;
import java.util.Optional;

public interface ChefRepository {
    List<Chef> findAll();
    Chef findByChefId(String chefId);
    Optional<Chef> findById(Long id);
    Chef save(Chef chef);
    void deleteById(Long id);
}
