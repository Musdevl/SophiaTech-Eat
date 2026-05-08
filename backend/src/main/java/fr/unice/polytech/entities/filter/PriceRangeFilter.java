package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.services.DishService;

import java.util.ArrayList;
import java.util.List;

public class PriceRangeFilter implements Filter {

    private float min;
    private float max;

    private final DishService dishService;

    public PriceRangeFilter() {
        min = 0;
        max = 9999;
        dishService = new DishService();
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {
        List<Restaurant> filteredRestaurants = new ArrayList<>();
        for(Restaurant restaurant : restaurants){
            for (int dishId : restaurant.getDishes()) {
                Dish dish = dishService.getDish(dishId);
                if(dish.getPrice() >= min && dish.getPrice() <= max){
                    filteredRestaurants.add(restaurant);
                    break;
                    // No needs to continue because we know that this restaurant has a dish in the requested price range.
                }
            }
        }
        return filteredRestaurants;
    }

    @Override
    public void reset() {
        this.min = 0;
        this.max = Integer.MAX_VALUE;
    }

    public void setMin(float min){
        if(min <= max && min >= 0) this.min = min;
    }

    public void setMax(float max){
        if(max >= min && max >= 0) this.max = max;
    }

    // TODO : Pour modifier min et max simultanément il faudra utiliser setMinMax() car si on a min > max ou max < min ça va bloquer setMin() ou setMax()...
    public void setMinMax(float minToChange, float maxToChange){
        if(minToChange <= maxToChange && minToChange >= 0) {
            this.min = minToChange;
            this.max = maxToChange;
        }
    }
}