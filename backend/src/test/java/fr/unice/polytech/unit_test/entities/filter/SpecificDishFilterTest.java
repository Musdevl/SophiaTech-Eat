package fr.unice.polytech.unit_test.entities.filter;

import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.filter.SpecificDishFilter;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.services.DishService;
import fr.unice.polytech.services.RestaurantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class SpecificDishFilterTest {

    private List<Restaurant> restaurants;
    private SpecificDishFilter specificDishFilter;
    private final DishService dishService = new DishService();
    private final RestaurantService restaurantService = new RestaurantService();
    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Restaurant restaurant3;


    @BeforeEach
    public void setUp() {
        restaurants = new ArrayList<>();

        restaurantService.clearRepository();
        restaurant1 = restaurantService.createRestaurant("Resto Veggie", "Dorian","Nice", "RESTAURANT", "ITALIAN", "empty_picture");
        restaurant2 = restaurantService.createRestaurant("Vegan Paradise", "Dorian","Cannes", "RESTAURANT", "MEXICAN", "empty_picture");
        restaurant3 = restaurantService.createRestaurant("Mix Gourmet", "Dorian","Antibes", "RESTAURANT", "AMERICAN", "empty_picture");

        // Création des plats avec leurs régimes
        Dish dish1 = dishService.createDish("Lasagnes végétariennes", 12.5, restaurant1.getId(), new HashMap<>(),
                List.of("VEGETARIAN"), "MAINCOURSE", "PASTA","empty_picture");

        Dish dish2 = dishService.createDish("Tacos vegan", 10.0, restaurant2.getId(), new HashMap<>(),
                List.of("VEGAN"), "MAINCOURSE", "BURGER","empty_picture");

        Dish dish3 = dishService.createDish("Poulet rôti", 15.0, restaurant1.getId(), new HashMap<>(),
                List.of("NONE"), "MAINCOURSE", "NONE","empty_picture");

        Dish dish4 = dishService.createDish("Pizza veggie", 13.0, restaurant3.getId(), new HashMap<>(),
                List.of("VEGETARIAN"), "MAINCOURSE", "PIZZA","empty_picture");



        // Attribution des plats aux restaurants (par ID)
        restaurantService.addDishToRestaurant(restaurant1.getId(), dish1.getId());
        restaurantService.addDishToRestaurant(restaurant1.getId(), dish3.getId());
        restaurantService.addDishToRestaurant(restaurant2.getId(), dish2.getId());
        restaurantService.addDishToRestaurant(restaurant3.getId(), dish4.getId());

        // Constitution de la liste
        restaurants.add(restaurant1);
        restaurants.add(restaurant2);
        restaurants.add(restaurant3);

        specificDishFilter = new SpecificDishFilter();
    }

    @Test
    public void testFilter() {
        // // Filtre vide -> tous
        assertEquals(restaurants, specificDishFilter.filter(restaurants));

        // filtre : VEGETARIAN -> restaurant1 + restaurant3
        specificDishFilter.setDietInfo(DietInformation.VEGETARIAN);
        assertEquals(List.of(restaurant1, restaurant3), specificDishFilter.filter(restaurants));

        // filtre :VEGETARIAN + VEGAN -> restaurant2 + restaurant 3
        specificDishFilter.setDietInfo(DietInformation.VEGAN);
        assertEquals(List.of(restaurant1, restaurant2, restaurant3), specificDishFilter.filter(restaurants));

        //Filtre reste
        specificDishFilter.reset();

        //filtre : VEGAN -> restaurant2
        specificDishFilter.setDietInfo(DietInformation.VEGAN);
        assertEquals(List.of(restaurant2), specificDishFilter.filter(restaurants));

        // Filtre reset -> tous
        specificDishFilter.reset();
        assertEquals(restaurants, specificDishFilter.filter(restaurants));
    }
}