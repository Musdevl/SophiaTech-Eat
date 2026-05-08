package fr.unice.polytech.services;

import exception.restaurant.DishDoesNotExist;
import fr.unice.polytech.api.Env;
import fr.unice.polytech.api.HttpUtils;
import fr.unice.polytech.api.Serializer.DishSerializer;
import fr.unice.polytech.entities.dish.OrderedDish;
import fr.unice.polytech.entities.order.Order;
import fr.unice.polytech.repositories.DishRepository;
import fr.unice.polytech.repositories.RestaurantRepository;
import fr.unice.polytech.utils.factory.DishFactory;
import fr.unice.polytech.entities.dish.Dish;

import java.util.HashMap;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class DishService {

    public final DishFactory dishFactory;

    public final static DishRepository dishRepository = new DishRepository();

    public DishService(){
        dishFactory = new DishFactory();
    }

    public Dish createDish(String name, double price, int restaurantId, HashMap<String, Integer> toppings, List<String> diet, String dishType, String dishSubType, String picture) {
        Dish dish = dishFactory.create(name, price, restaurantId, toppings, diet, dishType, dishSubType, picture);
        dishRepository.add(dish);
        return dish;
    }

    public void removeDish(int dishId){
        dishRepository.remove(dishId);
    }

    public List<Dish> getDishes(int restaurantId) {
        return dishRepository.getDishesFromRestaurant(restaurantId);
    }

    public void editDish(int restaurantId, int DishId,String dishName, double price, HashMap<String, Integer> toppings, List<String> diets, String dishType, String dishSubType) {
        Dish dish = null;
        for(Dish d : getDishes(restaurantId)){
            if(d.getId() == DishId){
                dish = d;
                if(isDishInOngoingOrder(DishId)){
                    throw new RuntimeException("RestaurantService - Dish is in an ongoing order");
                }
            }
        }

        if(dish == null){
            throw new DishDoesNotExist();
        }

        dish.update(dishName,
                price,
                dishFactory.createToppings(toppings),
                dishFactory.createDietInformation(diets),
                dishFactory.createDishType(dishType),
                dishFactory.createSubDishType(dishSubType));
        dishRepository.update(dish);

    }

    public Dish getDish(int dishId){
        Optional<Dish> dish = dishRepository.getById(dishId);
        if(dish.isPresent()){
            return dish.get();
        }
        throw new DishDoesNotExist();
    }

    private boolean isDishInOngoingOrder(int dishId){
        try{
            String onGoingOrderDishIdsJson = HttpUtils.getJson(Env.get("ORDER_SERVICE_URL") + "orders/on-going-orders/dishes");
            List<Integer> onGoingOrderIds = DishSerializer.jsonToDishIds(onGoingOrderDishIdsJson);
            return onGoingOrderIds.contains(dishId);
        } catch (Exception e){
            System.out.println("[DishService] - Failed to retrieve on going order indexes");
            return false;
        }
    }

    public void clearRepository(){

    }


}
