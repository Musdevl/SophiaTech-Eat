package fr.unice.polytech.repositories;

import exception.restaurant.DishDoesNotExist;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.utils.logger.Logger;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

public class DishRepository extends AbstractRepository<Integer, Dish> {

    public List<Dish> getDishesFromRestaurant(int restaurantId){
        List<Dish> restaurant_dishes = new ArrayList<>();
        for(Dish dish : repository.values()){
            if(dish.getRestaurantId() == restaurantId){
                Logger.moreInfo("Get dish : " + dish.getName());
                restaurant_dishes.add(dish);
            }
        }
        return restaurant_dishes;
    }

    public void remove(int dishId){
        try{
            repository.remove(dishId);
        } catch (Exception e) {
            throw new RuntimeException("Failed To Remove Dish with the id : " + dishId);
        }
    }

    public Optional<Dish> getById(int dishId){
            return Optional.ofNullable(repository.get(dishId));
    }

    public void update(Dish dish){
        repository.put(dish.getId(), dish);
    }

    public void add(Dish dish){
        repository.put(dish.getId(), dish);
    }

}
