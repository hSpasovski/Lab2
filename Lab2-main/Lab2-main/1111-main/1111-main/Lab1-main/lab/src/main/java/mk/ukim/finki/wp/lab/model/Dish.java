package mk.ukim.finki.wp.lab.model;

import lombok.*;

@Data
public class Dish {
    private static Long counter = 1L;
    private Long id;
    private String dishId;
    private String name;
    private String cuisine;
    private int preparationTime;

    public Dish (){}
    public Dish(String dishId, String name, String cuisine, int preparationTime) {
        this.id = counter++;
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }

    public Object getId() {
        return id;
    }
}
