package fr.unice.polytech.facades;

import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.filter.Filter;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.order.Location;
import fr.unice.polytech.services.DishService;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.entities.restaurant.Schedule;
import fr.unice.polytech.services.FilterService;
import fr.unice.polytech.services.RestaurantService;
import fr.unice.polytech.services.ScheduleService;
import fr.unice.polytech.utils.logger.Logger;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

public class RestaurantFacade {

    private final FilterService filterService;
    private final RestaurantService restaurantService;
    private final ScheduleService scheduleService;

    private final DishService dishService;

    public RestaurantFacade(){
        filterService = new FilterService();
        scheduleService = new ScheduleService();
        restaurantService = new RestaurantService();
        dishService = new DishService();
    }

    public Restaurant getRestaurant(int restaurantId){
        Logger.log("Get restaurant with id " + restaurantId);
        return restaurantService.getRestaurant(restaurantId);
    }

    public List<Restaurant> getRestaurantsFromOwner(String owner){
        Logger.log("Get restaurants from owner " + owner);
        return restaurantService.getRestaurantsFromOwner(owner);
    }


    public Dish addDish(String name, double price, int restaurantId, HashMap<String, Integer> toppings, List<String> diet, String dishType, String dishSubType, String picture){
        Dish newDish = dishService.createDish(name, price, restaurantId, toppings, diet, dishType, dishSubType, picture);
        restaurantService.addDishToRestaurant(restaurantId, newDish.getId());
        return newDish;
    }

    public void removeDish(int restaurantId, int dishId){
        Logger.moreInfo("Removing dish with id " + dishId);
        restaurantService.removeDishFromRestaurant(dishId, restaurantId);
        dishService.removeDish(dishId);
    }

    public void editDish(int restaurantId, int dishId, String dishName, double price, HashMap<String,Integer> toppings, List<String> diet, String dishType, String dishSubType){
        Logger.log("Edit dish : " + dishName);
        Logger.moreInfo("Params :\n\t- restaurantId = " + restaurantId + "\n\t- dishId = " + dishId + "\n\t- dishName = " + dishName + "\n\t- price = " + price + "\n\t- toppings = " + toppings + "\n\t- diet = " + diet + "\n\t- dishType = " + dishType + "\n\t- dishSubType = " + dishSubType);
        dishService.editDish(restaurantId, dishId, dishName, price, toppings, diet, dishType, dishSubType);
    }

    public void addSchedule(int restaurantId, int startHour, int startMinutes, int endHour, int endMinutes, DayOfWeek dayOfWeek, int capacity){
        Logger.log("Add schedule to restaurant " + restaurantId);
        Logger.moreInfo("Schedule infos : " + restaurantId + " time " + startHour + ":" + startMinutes + " " + endHour + ":" + endMinutes + ", day " + dayOfWeek + "" + capacity);
        scheduleService.addSchedule(restaurantId, startHour, startMinutes, endHour, endMinutes, dayOfWeek, capacity);
    }

    public void removeSchedule(int scheduleId, int restaurantId){
        Logger.log("Remove schedule from restaurant " + restaurantId);
        scheduleService.removeSchedule(scheduleId, restaurantId);
    }

    public void editScheduleCapacity(int restaurantId, int scheduleId, int newCapacity){
        Logger.log("Edit schedule capacity " + scheduleId + " new capacity " + newCapacity);
        scheduleService.editScheduleCapacity(restaurantId, scheduleId, newCapacity);
    }

    public List<Schedule> getSchedules(int restaurantId){
        List<Schedule> schedules = new ArrayList<>();
        Logger.log("Get schedules from restaurant " + restaurantId);
        for(int scheduleId : scheduleService.getSchedules(restaurantId)){
            schedules.add(scheduleService.getSchedule(scheduleId, restaurantId));
        }
        return schedules;
    }


    public Restaurant createRestaurant(String restaurantName, String owner, String address, String establishmentType, String cookingType, String picture){
        return restaurantService.createRestaurant(restaurantName, owner, address, establishmentType,  cookingType, picture);
    }

    public List<Restaurant> getRestaurants(List<Filter> filters){
        Logger.log("Get restaurants");
        for(Filter filter : filters){
            Logger.moreInfo("filter " + filter.getClass().getSimpleName());
        }
        List<Restaurant> restaurants = restaurantService.getRestaurants();
        return filterService.applyFilters(restaurants, filters);
    }

    public Dish getDish(int dishId){
        Logger.log("Get dish with id " + dishId);
        return dishService.getDish(dishId);
    }

    public List<Dish> getDishesFromRestaurant(int restaurantId){
        Logger.log("Get dish for restaurant with id : " + restaurantId);
        return dishService.getDishes(restaurantId);
    }

    public Schedule getSchedule(int scheduleId, int restaurantId){
        Logger.log("Get schedule with id " + scheduleId + " and restaurant " + restaurantId);
        return scheduleService.getSchedule(scheduleId, restaurantId);
    }

    public int getScheduleCapacity(int scheduleId, int restaurantId){
        Logger.log("Capacity for schedule : " + scheduleId + " and restaurant " + restaurantId);
        return getSchedule(scheduleId, restaurantId).getCapacity();
    }

    public void decrementScheduleCapacity(int scheduleId, int restaurantId){
        Logger.log("Decrement capacity for schedule : " + scheduleId + " and restaurant " + restaurantId);
        scheduleService.decrementScheduleCapacity(scheduleId, restaurantId);
    }

    public void incrementScheduleCapacity(int scheduleId, int restaurantId){
        Logger.log("Increment capacity for schedule : " + scheduleId + " and restaurant " + restaurantId);
        scheduleService.incrementScheduleCapacity(scheduleId, restaurantId);
    }
    
    public List<Location> getLocations(){
        Logger.log("Get all locations");
        return Arrays.asList(Location.values());
    }
}
