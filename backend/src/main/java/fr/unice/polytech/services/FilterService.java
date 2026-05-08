package fr.unice.polytech.services;

import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.filter.Filter;

import java.util.ArrayList;
import java.util.List;

public class FilterService {


    public FilterService() {}


    public List<Restaurant> applyFilters(List<Restaurant> restaurants, List<Filter> filters) {
        List<Restaurant> filteredRestaurants = new ArrayList<>(restaurants);

        for (Filter f : filters) {
            filteredRestaurants = f.filter(filteredRestaurants);
        }

        return filteredRestaurants;
    }


}
