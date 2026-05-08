package fr.unice.polytech.services;

import exception.api.InvalidUserInput;
import exception.restaurant.RestaurantAlreadyExist;
import exception.restaurant.RestaurantDoesNotExist;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.repositories.RestaurantRepository;
import fr.unice.polytech.utils.factory.RestaurantFactory;

import java.util.*;

public class RestaurantService {

    private final RestaurantFactory restaurantFactory;
    private static final RestaurantRepository restaurantRepository = new RestaurantRepository();

    public RestaurantService() {
        this.restaurantFactory = new RestaurantFactory();
    }

    public void addDishToRestaurant(int restaurantId, int dishId) {
        Restaurant restaurant = getRestaurant(restaurantId);
        restaurant.addDish(dishId);
        restaurantRepository.update(restaurant);
    }

    public void removeDishFromRestaurant(int dishId, int restaurantId) {
        Restaurant restaurant = getRestaurant(restaurantId);
        restaurant.removeDish(dishId);
        restaurantRepository.update(restaurant);
    }

    public List<Restaurant> getRestaurantsFromOwner(String owner){
        List<Restaurant> restaurants = new ArrayList<>();
        for(Restaurant r : restaurantRepository.getRestaurants()){
            if(r.getOwner().equals(owner)){
                restaurants.add(r);
            }
        }
        return restaurants;
    }

    public Restaurant createRestaurant(String restaurantName, String owner, String address, String establishmentType, String cookingType, String picture){
        for(Restaurant r : restaurantRepository.getRestaurants()){
            if(r.getName().equals(restaurantName) && r.getAddress().equals(address)){
                throw new RestaurantAlreadyExist();
            }
        }
        Restaurant newRestaurant = restaurantFactory.create(restaurantName, owner, address, establishmentType, cookingType, picture);
        restaurantRepository.add(newRestaurant);
        return newRestaurant;
    }

    public void updateRestaurant(Restaurant restaurant){
        restaurantRepository.update(restaurant);
    }

    public List<Restaurant> getRestaurants(){
        return restaurantRepository.getRestaurants();
    }

    public Restaurant getRestaurant(int restaurantId) {
        Optional<Restaurant> r = restaurantRepository.getById(restaurantId);
        if (r.isPresent()) {
            return r.get();
        }
        throw new RestaurantDoesNotExist();
    }

    public void addRestaurant(Restaurant restaurant){
        restaurantRepository.add(restaurant);
    }

    public void clearRepository(){
        restaurantRepository.clear();
    }

}