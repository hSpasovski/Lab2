package mk.ukim.finki.wp.lab.model;

import lombok.Getter;
import lombok.Setter;


import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class Chef {
    @Getter
    private Long id;
    @Getter
    private String firstName;
    @Getter
    private String lastName;
    @Getter
    private String bio;
    @Getter
    private List<Dish> dishes;

    public Chef(Long id, String firstName, String lastName, String bio) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.bio = bio;
        this.dishes = new ArrayList<>();

    }



}
