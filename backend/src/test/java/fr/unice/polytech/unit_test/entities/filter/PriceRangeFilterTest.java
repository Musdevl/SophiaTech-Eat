package fr.unice.polytech.unit_test.entities.filter;

import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.filter.PriceRangeFilter;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.services.DishService;
import fr.unice.polytech.services.RestaurantService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class PriceRangeFilterTest {

    private List<Restaurant> restaurants;
    private PriceRangeFilter priceRangeFilter;
    private final RestaurantService restaurantService = new RestaurantService();
    private final DishService dishService = new DishService();
    private Restaurant restaurant1;
    private Restaurant restaurant2;
    private Restaurant restaurant3;

    @BeforeEach
    public void setUp() {

        this.restaurants = new ArrayList<>();
        
        this.restaurantService.clearRepository();
        this.dishService.clearRepository();

        restaurant1 = restaurantService.createRestaurant("Resto Veggie", "Dorian","Nice", "RESTAURANT", "ITALIAN", "empty_picture");
        restaurant2 = restaurantService.createRestaurant("Vegan Paradise", "Dorian","Cannes", "RESTAURANT", "MEXICAN","empty_picture");
        restaurant3 = restaurantService.createRestaurant("Mix Gourmet", "Dorian","Antibes", "RESTAURANT", "AMERICAN","empty_picture");

        // Création des plats avec leurs régimes
        Dish dish1 = dishService.createDish("Lasagnes végétariennes", 19.5, restaurant1.getId(), new HashMap<>(),
                List.of("VEGETARIAN"), "MAINCOURSE", "PASTA", "empty_picture");

        Dish dish2 = dishService.createDish("Tacos vegan", 24.0, restaurant2.getId(), new HashMap<>(),
                List.of("VEGAN"), "MAINCOURSE", "BURGER","empty_picture");

        Dish dish3 = dishService.createDish("Poulet rôti", 20.0, restaurant1.getId(), new HashMap<>(),
                List.of("NONE"), "MAINCOURSE", "NONE","empty_picture");

        Dish dish4 = dishService.createDish("Pizza veggie", 14.0, restaurant3.getId(), new HashMap<>(),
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

        priceRangeFilter = new PriceRangeFilter();
    }

    @Test
    public void testFilter() {
        // Filtre : 10-20 -> restaurant1, restaurant3
        priceRangeFilter.setMinMax(10, 20);
        assertEquals(List.of(restaurant1, restaurant3), priceRangeFilter.filter(restaurants));

        // Filtre : 22-26 -> restaurant2
        priceRangeFilter.setMinMax(22, 26);
        assertEquals(List.of(restaurant2), priceRangeFilter.filter(restaurants));

        // Filtre : 19-22 -> restaurant1
        priceRangeFilter.setMinMax(19, 22);
        assertEquals(List.of(restaurant1), priceRangeFilter.filter(restaurants));

        // Filtre : 60-80 -> rien
        priceRangeFilter.setMinMax(60, 80);
        assertEquals(List.of(), priceRangeFilter.filter(restaurants));

        // Filtre reset -> tous
        priceRangeFilter.reset();
        assertEquals(restaurants, priceRangeFilter.filter(restaurants));
    }
}
