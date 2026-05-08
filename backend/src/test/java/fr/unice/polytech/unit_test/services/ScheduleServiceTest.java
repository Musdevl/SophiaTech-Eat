package fr.unice.polytech.unit_test.services;

import exception.restaurant.InvalidTimeRangeException;
import exception.restaurant.ScheduleDoesNotExist;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.services.RestaurantService;
import fr.unice.polytech.services.ScheduleService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class ScheduleServiceTest {


    private ScheduleService scheduleService;
    private Restaurant restaurant;

    @BeforeEach
    void setUp() {
        RestaurantService restaurantService = new RestaurantService();
        restaurantService.clearRepository();
        scheduleService = new ScheduleService();
        restaurant = restaurantService.createRestaurant("Chez Dorian", "Dorian","A votre avis ?", "NONE", "NONE", "empty_picture ");
    }

    @Test
    void getSchedules() {
        assertTrue(scheduleService.getSchedules(restaurant.getId()).isEmpty());
        Schedule s = new Schedule(LocalTime.of(10, 0), LocalTime.of(10, 30), DayOfWeek.MONDAY, 5);
        restaurant.addSchedule(s.getId());
        assertEquals(1, scheduleService.getSchedules(restaurant.getId()).size());
    }

    @Test
    void convertInsToLocalTime() {
        LocalTime time = scheduleService.convertInsToLocalTime(14, 45);
        assertEquals(LocalTime.of(14, 45), time);
    }

    @Test
    void addSchedule() {
        scheduleService.addSchedule(restaurant.getId(), 10, 0, 12, 0, DayOfWeek.MONDAY, 10);
        List<Integer> schedules = restaurant.getSchedules();
        assertEquals(4, schedules.size());

        restaurant.getSchedules().clear();
        scheduleService.addSchedule(restaurant.getId(), 12, 0, 10, 0, DayOfWeek.MONDAY, 5);
        assertEquals(4, restaurant.getSchedules().size());

        // On vérifie que les temps pas %30 sont refusés
        assertThrows(InvalidTimeRangeException.class, () ->
                scheduleService.addSchedule(restaurant.getId(), 10, 0, 11, 45, DayOfWeek.MONDAY, 5)
        );

        // On test le chevauchement
        assertThrows(InvalidTimeRangeException.class, () ->
                scheduleService.addSchedule(restaurant.getId(), 11, 0, 13, 0, DayOfWeek.MONDAY, 5)
        );
    }

    @Test
    void editScheduleCapacity() {
        scheduleService.addSchedule(restaurant.getId(), 10, 0, 11, 0, DayOfWeek.MONDAY, 10);
        Schedule s = scheduleService.getSchedule(restaurant.getSchedules().getFirst(), restaurant.getId());
        scheduleService.editScheduleCapacity(restaurant.getId(), s.getId(), 42);
        assertEquals(42, s.getCapacity());

        // id inexistant
        assertThrows(ScheduleDoesNotExist.class, () ->
                scheduleService.editScheduleCapacity(restaurant.getId(), 999, 12)
        );
    }

    @Test
    void removeSchedule() {
        scheduleService.addSchedule(restaurant.getId(), 10, 0, 10, 30, DayOfWeek.MONDAY, 10);
        int scheduleId = restaurant.getSchedules().getFirst();
        scheduleService.removeSchedule(scheduleId, restaurant.getId());
        assertTrue(restaurant.getSchedules().isEmpty());
    }

    @Test
    void decrementAndIncrementScheduleCapacity() {
        scheduleService.addSchedule(restaurant.getId(), 10, 0, 10, 30, DayOfWeek.MONDAY, 5);
        Schedule s =  scheduleService.getSchedule(restaurant.getSchedules().getFirst(), restaurant.getId());
        scheduleService.decrementScheduleCapacity(s.getId(), restaurant.getId());
        assertEquals(4, s.getCapacity());
        scheduleService.incrementScheduleCapacity(s.getId(), restaurant.getId());
        assertEquals(5, s.getCapacity());
    }

    @Test
    void isTimeInSchedule() {
        //Schedule s = new Schedule(LocalTime.of(10, 0), LocalTime.of(10, 30), DayOfWeek.MONDAY, 5);
        scheduleService.addSchedule(restaurant.getId(), 10,0,10,30,DayOfWeek.MONDAY,5);
        Schedule s = scheduleService.getSchedule(restaurant.getSchedules().getFirst(), restaurant.getId());
        assertTrue(scheduleService.isTimeInSchedule(s.getId(), restaurant.getId(), LocalTime.of(10, 15)));
        assertTrue(scheduleService.isTimeInSchedule(s.getId(), restaurant.getId(), LocalTime.of(10, 0)));
        assertTrue(scheduleService.isTimeInSchedule(s.getId(), restaurant.getId(), LocalTime.of(10, 30)));
        assertFalse(scheduleService.isTimeInSchedule(s.getId(), restaurant.getId(), LocalTime.of(9, 59)));
        assertFalse(scheduleService.isTimeInSchedule(s.getId(), restaurant.getId(), LocalTime.of(10, 31)));
    }

    @Test
    void isScheduleAvailable() {
        scheduleService.addSchedule(restaurant.getId(), 10,0,10,30,DayOfWeek.MONDAY,5);
        scheduleService.addSchedule(restaurant.getId(), 10, 30,11,0,DayOfWeek.MONDAY,0);
        Schedule availableSchedule = scheduleService.getSchedule(restaurant.getSchedules().getFirst(), restaurant.getId());
        Schedule unvavailableSchedule = scheduleService.getSchedule(restaurant.getSchedules().getLast(), restaurant.getId());
        assertTrue(scheduleService.isScheduleAvailable(availableSchedule.getId(), restaurant.getId()));
        assertFalse(scheduleService.isScheduleAvailable(unvavailableSchedule.getId(), restaurant.getId()));
    }
}
