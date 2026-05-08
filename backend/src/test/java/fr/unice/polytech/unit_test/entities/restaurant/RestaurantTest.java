package fr.unice.polytech.unit_test.entities.restaurant;

import exception.restaurant.ScheduleDoesNotExist;
import fr.unice.polytech.entities.dish.DishSubType;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.dish.DishType;
import fr.unice.polytech.entities.restaurant.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

class RestaurantTest {

    Restaurant restaurant;

    @BeforeEach
    void setUp() {
        restaurant = new Restaurant("Pizza DeLaMama","Dorian", "E310", EstablishmentType.RESTAURANT, CookingType.ITALIAN,"empty_picture");
    }

    @Test
    void addDish() {
        Dish pizza = new Dish("Pizza", 32, restaurant.getId(), DishType.MAINCOURSE, DishSubType.PIZZA,"empty_picture");

        restaurant.addDish(pizza.getId());

        List<Integer> dishes = restaurant.getDishes();
        assertEquals(1, dishes.size());
        assertTrue(dishes.contains(pizza.getId()));
    }

    @Test
    void removeDish() {
        Dish pizza = new Dish("Pizza", 32, restaurant.getId(), DishType.MAINCOURSE, DishSubType.PIZZA,"empty_picture");
        Dish pasta = new Dish("Pates", 31, restaurant.getId(), DishType.MAINCOURSE, DishSubType.PASTA,"empty_picture");

        restaurant.addDish(pizza.getId());
        restaurant.addDish(pasta.getId());

        restaurant.removeDish(pizza.getId());

        List<Integer> dishes = restaurant.getDishes();
        assertEquals(1, dishes.size());
        assertFalse(dishes.contains(pizza.getId()));
        assertTrue(dishes.contains(pasta.getId()));
    }

    @Test
    void removeNotExistingDish(){

        NoSuchElementException removeException = null;

        try{
            this.restaurant.removeDish(-42);
        }
        catch(Exception e){
            assertEquals(NoSuchElementException.class, e.getClass());
            if(e.getClass() == NoSuchElementException.class)
                removeException = (NoSuchElementException) e;
        }

        assertNotNull(removeException);
    }


    @Test
    void removeSchedule(){
        Schedule schedule = new Schedule(LocalTime.of(10, 0), LocalTime.of(10, 30), DayOfWeek.MONDAY, 5);
        this.restaurant.addSchedule(schedule.getId());

        assertEquals(1, this.restaurant.getSchedules().size());

        this.restaurant.removeSchedule(schedule.getId());

        assertEquals(0, this.restaurant.getSchedules().size());

    }


    @Test
    void removeScheduleNotExisting() {
        Schedule schedule = new Schedule(LocalTime.of(10, 0), LocalTime.of(12, 0), DayOfWeek.MONDAY, 5);
        this.restaurant.addSchedule(schedule.getId());

        assertEquals(1, this.restaurant.getSchedules().size());

        // Capturer l'exception et vérifier son message
        ScheduleDoesNotExist exception = assertThrows(ScheduleDoesNotExist.class, () -> {
            this.restaurant.removeSchedule(-42);
        });

        assertEquals("Schedule Does Not Exist", exception.getMessage());
        assertEquals(1, this.restaurant.getSchedules().size());
    }
}
