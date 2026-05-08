package fr.unice.polytech.unit_test.services;

import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.DishSubType;
import fr.unice.polytech.entities.dish.DishType;
import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.entities.restaurant.EstablishmentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.repositories.DishRepository;
import fr.unice.polytech.services.DishService;
import fr.unice.polytech.services.RestaurantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantServiceTest {

    private RestaurantService restaurantService;
    private Restaurant restaurant;
    private Dish pizza;

    @BeforeEach
    void setUp() {
        restaurantService = new RestaurantService();
        restaurantService.clearRepository();
        DishService dishService = new DishService();
        dishService.clearRepository();

        restaurant = restaurantService.createRestaurant("La broche Villard", "Dorian","31 rue Villard", "RESTAURANT", "NONE", "empty_picture");
        pizza = dishService.createDish("Pizza", 10, restaurant.getId(), new HashMap<>(),new ArrayList<>(),"MAINCOURSE" , "PIZZA","empty_picture");

    }

    @Test
    void addRestaurantTest(){
        Restaurant newRestaurant = new Restaurant("Le Dorian malicieux", "Dorian","Chez Dorian", EstablishmentType.RESTAURANT, CookingType.ITALIAN, "empty_picture");
        restaurantService.addRestaurant(newRestaurant);
        assertTrue(restaurantService.getRestaurants().contains(newRestaurant));
    }

    @Test
    void createRestaurantTest(){
        Restaurant created = restaurantService.createRestaurant("Au petit Villard", "Dorian","La rochette (chez Dorian en gros)", "RESTAURANT", "MEXICAN","empty_picture");
        assertNotNull(created);
        assertTrue(restaurantService.getRestaurants().contains(created));
    }

    @Test
    void addDishToRestaurantTest(){
        restaurantService.addDishToRestaurant(restaurant.getId(), pizza.getId());
        Restaurant updated = restaurantService.getRestaurant(restaurant.getId());

        assertTrue(updated.getDishes().contains(pizza.getId()));
    }

    @Test
    void removeDishFromRestaurantTest(){
        restaurantService.addDishToRestaurant(restaurant.getId(), pizza.getId());
        assertTrue(restaurant.getDishes().contains(pizza.getId()));

        restaurantService.removeDishFromRestaurant(pizza.getId(), restaurant.getId());

        assertFalse(restaurant.getDishes().contains(pizza.getId()));
    }

    @Test
    void getRestaurantTest(){
        Restaurant found = restaurantService.getRestaurant(restaurant.getId());
        assertEquals(restaurant, found);
    }

    @Test
    void getRestaurantsTest(){
        List<Restaurant> list = restaurantService.getRestaurants();
        assertEquals(1, list.size());
        assertEquals(restaurant, list.getFirst());
    }
}
