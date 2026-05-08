package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.restaurant.Restaurant;

import java.util.List;

public interface Filter {

    List<Restaurant> filter(List<Restaurant> restaurants);

    void reset();
}
