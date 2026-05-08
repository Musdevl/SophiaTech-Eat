package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.entities.restaurant.Restaurant;

import java.util.ArrayList;
import java.util.List;

public class CookingTypeFilter implements Filter {
    private final List<CookingType> cookingTypes;

    public CookingTypeFilter(){
        this.cookingTypes = new ArrayList<>();
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {
        if (this.cookingTypes.isEmpty()) return restaurants;
        List<Restaurant> filteredRestaurants = new ArrayList<>();

        for (Restaurant restaurant : restaurants) {
            if (cookingTypes.contains(restaurant.getCookingType())) {
                filteredRestaurants.add(restaurant);
            }
        }
        return filteredRestaurants;
    }

    @Override
    public void reset() {
        this.cookingTypes.clear();
    }

    public void setCookingTypes(List<String> cookingTypes) {
        this.reset();
        for(String s : cookingTypes){
            this.cookingTypes.add(CookingType.valueOf(s));
        }
    }
}
