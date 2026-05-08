package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.repositories.DishRepository;
import fr.unice.polytech.services.DishService;

import java.util.ArrayList;
import java.util.List;

public class SpecificDishFilter implements Filter {

    private List<DietInformation> dietInfo;
    private final DishService dishService;

    public SpecificDishFilter() {
        dietInfo = new ArrayList<>();
        dishService = new DishService();
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {
        if(dietInfo.isEmpty()) return restaurants;
        List<Restaurant> filteredRestaurants = new ArrayList<>();
        for( Restaurant restaurant : restaurants ) {
            for(int dishId : restaurant.getDishes()) {
                Dish dish = dishService.getDish(dishId);
                for(DietInformation dishDietInfo: dish.getDiet()){
                    if(this.dietInfo.contains(dishDietInfo) && !filteredRestaurants.contains(restaurant)) {
                        filteredRestaurants.add(restaurant);
                        break;
                    }
                }
            }
        }
        return filteredRestaurants;
    }

    @Override
    public void reset() {
        this.dietInfo = new ArrayList<>();
    }

    public void setDietInfo(DietInformation dietInfo) {
        if(!this.dietInfo.contains(dietInfo)) this.dietInfo.add(dietInfo);
    }
}
