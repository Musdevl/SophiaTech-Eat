package fr.unice.polytech.unit_test.entities.filter;

import fr.unice.polytech.entities.filter.AvailabilityFilter;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.services.RestaurantService;
import fr.unice.polytech.services.ScheduleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class AvailabilityFilterTest {

    private List<Restaurant> restaurantList;
    private AvailabilityFilter availabilityFilter;

    @BeforeEach
    public void setUp() {
        RestaurantService restaurantService = new RestaurantService();
        ScheduleService scheduleService = new ScheduleService();

        availabilityFilter = new AvailabilityFilter();
        restaurantList = new ArrayList<>();

        Restaurant restaurant1 = restaurantService.createRestaurant("Chez Dorian", "Dorian","A votre avis ?", "NONE", "NONE", "empty_picture");

        scheduleService.addSchedule(restaurant1.getId(), 10, 0,10,30, DayOfWeek.MONDAY,5);
        scheduleService.addSchedule(restaurant1.getId(), 10, 0,10,30,DayOfWeek.SUNDAY,5);

        // Ce restaurant n'est pas ouvert de la semaine
        Restaurant restaurant2 = restaurantService.createRestaurant("Chez Gégé", "Dorian","Le petit coin sympa", "NONE", "NONE", "empty_picture");

        Restaurant restaurant3 = restaurantService.createRestaurant("L'obligée", "Dorian","Place Giroud", "NONE", "NONE", "empty_picture");


        scheduleService.addSchedule(restaurant3.getId(), 18, 0,18,30,DayOfWeek.SUNDAY,5);
        scheduleService.addSchedule(restaurant3.getId(), 20, 30,21,0,DayOfWeek.SUNDAY,5);

        restaurantList.add(restaurant1);
        restaurantList.add(restaurant2);
        restaurantList.add(restaurant3);

    }

    @Test
    public void testFilter() {
        // Seul le restaurant 1 est ouvert à cette heure.
        availabilityFilter.setTime(10, 20);
        assertEquals(availabilityFilter.filter(restaurantList), List.of(restaurantList.getFirst()));

        // Seul le restaurant 3 est ouvert à cette heure.
        availabilityFilter.setTime(20, 56);
        assertEquals(availabilityFilter.filter(restaurantList), List.of(restaurantList.get(2)));
    }
}
