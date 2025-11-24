package mk.ukim.finki.wp.lab.model;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.Getter;
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Dish {
    private static Long counter = 0L;
    private Long id;
    @Getter
    @Setter
    private Chef chef;
    @Getter
    @Setter
    private String dishId;
    @Getter
    @Setter
    private String name;
    @Getter
    @Setter
    private String cuisine;
    @Getter
    @Setter
    private int preparationTime;

    public Dish(String dishId, String name, String cuisine, int preparationTime) {
        this.id = ++counter;
        this.dishId = dishId;
        this.name = name;
        this.cuisine = cuisine;
        this.preparationTime = preparationTime;
    }

    public Object getId() {
        return id;
    }
}
