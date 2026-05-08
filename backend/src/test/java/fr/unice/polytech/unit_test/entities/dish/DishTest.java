package fr.unice.polytech.unit_test.entities.dish;

import fr.unice.polytech.entities.dish.*;
import fr.unice.polytech.entities.restaurant.CookingType;
import fr.unice.polytech.entities.restaurant.EstablishmentType;
import fr.unice.polytech.entities.restaurant.Restaurant;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class DishTest {

    private Restaurant restaurant;
    private Dish dish1;

    @BeforeEach
    void setUp() {
        restaurant = new Restaurant("Pizza Palace", "Olivier","123 Rue de Nice", EstablishmentType.RESTAURANT, CookingType.ITALIAN, "empty_picture");
        dish1 = new Dish("Pizza", 10, restaurant.getId(), new ArrayList<>(), new ArrayList<>(), DishType.MAINCOURSE, DishSubType.PIZZA,"empty_picture");
    }

    @Test
    void testConstructorAndGetters() {
        assertEquals("Pizza", dish1.getName());
        assertEquals(10, dish1.getPrice());
        assertEquals(restaurant.getId(), dish1.getRestaurantId());
        assertNotNull(dish1.getToppings());
        assertNotNull(dish1.getDiet());
    }

    @Test
    void testSetters() {
        dish1.setName("Spaghetti");
        dish1.setPrice(15);
        List<Topping> toppings = new ArrayList<>();
        toppings.add(new Topping("Cheese", 2));
        dish1.setToppings(toppings);

        List<DietInformation> diet = new ArrayList<>();
        diet.add(DietInformation.VEGETARIAN);
        dish1.setDiet(diet);

        Restaurant newRestaurant = new Restaurant("Pasta House", "Olivier","456 Rue de Lyon", EstablishmentType.RESTAURANT, CookingType.ITALIAN, "empty_picture");
        dish1.setRestaurant(newRestaurant.getId());

        assertEquals("Spaghetti", dish1.getName());
        assertEquals(15, dish1.getPrice());
        assertEquals(toppings, dish1.getToppings());
        assertEquals(diet, dish1.getDiet());
        assertEquals(newRestaurant.getId(), dish1.getRestaurantId());
    }

    @Test
    void testUpdate() {

        dish1.update("Pizza Margherita", 12, new ArrayList<>(), new ArrayList<>(), DishType.MAINCOURSE, DishSubType.PIZZA);

        assertEquals("Pizza Margherita", dish1.getName());
        assertEquals(12, dish1.getPrice());
        assertEquals(restaurant.getId(), dish1.getRestaurantId());
        assertEquals(new ArrayList<>(), dish1.getToppings());
        assertEquals(new ArrayList<>(), dish1.getDiet());
    }

    @Test
    void testEquals() {
        Dish sameDish = new Dish("Pizza", 10, restaurant.getId(), new ArrayList<>(), new ArrayList<>(), DishType.MAINCOURSE, DishSubType.PIZZA,"empty_picture");
        Dish differentDish = new Dish("Pizza ananas", 12, restaurant.getId(), new ArrayList<>(), new ArrayList<>(), DishType.MAINCOURSE, DishSubType.PIZZA,"empty_picture");

        // equals basé sur name et price
        assertEquals(dish1, sameDish);
        assertNotEquals(dish1, differentDish);
        assertNotNull(dish1);
    }

}
