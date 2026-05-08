package fr.unice.polytech.entities.filter;

import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.services.ScheduleService;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AvailabilityFilter implements Filter {

    private LocalTime time;

    private final ScheduleService scheduleService;

    public AvailabilityFilter() {
        time = LocalTime.now();
        scheduleService = new ScheduleService();
    }

    @Override
    public List<Restaurant> filter(List<Restaurant> restaurants) {
        List<Restaurant> filteredRestaurants = new ArrayList<>();

        for(Restaurant restaurant : restaurants){
            for(int scheduleId : restaurant.getSchedules()){
                if(scheduleService.isTimeInSchedule(scheduleId, restaurant.getId(), time) && scheduleService.isScheduleAvailable(scheduleId, restaurant.getId())){
                    filteredRestaurants.add(restaurant);
                    break;
                }
            }
        }

        return filteredRestaurants;
    }

    @Override
    public void reset() {
        this.time = LocalTime.now();
    }

    public void setTime(int hour, int minute) {
        this.time = LocalTime.of(hour, minute);
    }
}
