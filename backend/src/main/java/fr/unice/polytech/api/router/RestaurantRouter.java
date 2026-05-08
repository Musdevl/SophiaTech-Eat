package fr.unice.polytech.api.router;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;
import fr.unice.polytech.api.DTO.DishDTO;
import fr.unice.polytech.api.DTO.RestaurantDTO;
import fr.unice.polytech.api.DTO.ScheduleDTO;
import fr.unice.polytech.api.Serializer.*;
import fr.unice.polytech.entities.filter.Filter;
import fr.unice.polytech.entities.restaurant.DayOfWeek;
import fr.unice.polytech.entities.restaurant.Restaurant;
import fr.unice.polytech.facades.RestaurantFacade;
import fr.unice.polytech.utils.logger.Logger;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.util.List;


import static fr.unice.polytech.api.Serializer.AbstractSerializer.getValue;

public class RestaurantRouter extends AbstractRouter {

    RestaurantFacade restaurantFacade = new RestaurantFacade();

    private final int port;

    public RestaurantRouter() {
        super();
        this.port = 8081;
        this.start();
    }

    public void start() {
        try {
            HttpServer server = HttpServer.create(new InetSocketAddress(port), 0);
            server.createContext("/", this);
            server.start();
            System.out.println("restaurantRouteur running on port " + port);
        }
        catch (IOException e){
            System.out.println("Erreur : restaurantRouteur server does not start correctly");
        }
    }


    protected Response handleGet(String[] parts) throws IOException {

        Response response = new Response(404, "No route found");

        // GET /restaurants/locations (MUST be BEFORE /restaurants/{restaurant_id})
        if (parts.length == 3 && parts[1].equals("restaurants") && parts[2].equals("locations")) {
            return new Response(200, LocationSerializer.locationToJson(this.restaurantFacade.getLocations()));
        }

        // GET /restaurants/{restaurant_id}
        else if (parts.length == 3 && parts[1].equals("restaurants")) {
            int restaurantId = Integer.parseInt(parts[2]);
            response.setStatus(200);
            response.setResponse(RestaurantSerializer.restaurantsToJson(restaurantFacade.getRestaurant(restaurantId)));
        }

        // GET /restaurants/{restaurant_id}/dishes
        else if (parts.length == 4 && parts[1].equals("restaurants") && parts[3].equals("dishes")) {
            int restaurantId = Integer.parseInt(parts[2]);
            response.setStatus(200);
            response.setResponse(DishSerializer.dishesToJson(restaurantFacade.getDishesFromRestaurant(restaurantId)));
        }

        // GET /restaurants/dishes/{dish_id}
        else if (parts.length == 4 && parts[1].equals("restaurants") && parts[2].equals("dishes")) {
            int dishId = Integer.parseInt(parts[3]);
            response.setStatus(200);
            response.setResponse(DishSerializer.dishToJson(restaurantFacade.getDish(dishId)));
        }

        // GET /restaurants/{restaurant_id}/schedules
        else if (parts.length == 4 && parts[1].equals("restaurants") && parts[3].equals("schedules")) {
            int restaurantId = Integer.parseInt(parts[2]);
            response.setStatus(200);
            response.setResponse(ScheduleSerializer.schedulesToJson(restaurantFacade.getSchedules(restaurantId)));
        }

        // GET /restaurants/{restaurant_id}/schedules/{schedule_id}
        else if (parts.length == 5 && parts[1].equals("restaurants") && parts[3].equals("schedules")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            response.setStatus(200);
            response.setResponse(ScheduleSerializer.schedulesToJson(restaurantFacade.getSchedule(scheduleId, restaurantId)));
        }

        // GET /restaurants/{restaurant_id}/schedules/{schedule_id}/capacity
        else if (parts.length == 6 && parts[1].equals("restaurants") && parts[3].equals("schedules") && parts[5].equals("capacity")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            int capacity = restaurantFacade.getScheduleCapacity(scheduleId,restaurantId);
            response.setStatus(200);
            response.setResponse(ScheduleSerializer.capacityToJson(capacity));
        }
        // GET /restaurants/owner/{owner_id}/restaurants
        else if(parts.length == 5 && parts[1].equals("restaurants") && parts[2].equals("owner") && parts[4].equals("restaurants")){
            String owner = parts[3];
            List<Restaurant> restaurants = this.restaurantFacade.getRestaurantsFromOwner(owner);
            response.setStatus(200);
            response.setResponse(RestaurantSerializer.restaurantsToJson(restaurants));
        }

        // GET /restaurants/{restaurant_id}/schedules/{schedules_id}/capacity/decrement
        else if(parts.length == 7 && parts[1].equals("restaurants") && parts[3].equals("schedules") && parts[5].equals("capacity") && parts[6].equals("decrement")){
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            restaurantFacade.decrementScheduleCapacity(scheduleId,restaurantId);
            response.setStatus(200);
            response.setResponse("Decrease capacity");
        }
        // GET /restaurants/{restaurant_id}/schedules/{schedules_id}/capacity/increment
        else if(parts.length == 7 && parts[1].equals("restaurants") && parts[3].equals("schedules") && parts[5].equals("capacity") && parts[6].equals("increment")){
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            restaurantFacade.incrementScheduleCapacity(scheduleId,restaurantId);
            response.setStatus(200);
            response.setResponse("Increase capacity");
        }

        return response;

    }
    protected Response handlePost(String[] parts, String  body) throws IOException {


        Response response = new Response(404, "No route found");


        // POST /restaurants -> filtrage
        if(parts.length == 2 && parts[1].equals("restaurants")){
            List<Filter> filters = FilterSerializer.fromJson(body);
            response.setStatus(201);
            response.setResponse(RestaurantSerializer.restaurantsToJson(restaurantFacade.getRestaurants(filters)));
            return response;
        }

        // POST /restaurants/create -> création
        else if (parts.length == 3 && parts[1].equals("restaurants") && parts[2].equals("create") ) {
            RestaurantDTO restaurantDTO = RestaurantSerializer.jsonToRestaurantDTO(body);
            Restaurant restaurant = this.restaurantFacade.createRestaurant(restaurantDTO.name, restaurantDTO.owner, restaurantDTO.address, restaurantDTO.establishmentType, restaurantDTO.cookingType, restaurantDTO.picture);
            response.setStatus(201);
            response.setResponse(RestaurantSerializer.restaurantsToJson(restaurant));
            return response;
        }

        // POST /restaurants/{restaurant_id}/dishes
        else if (parts.length == 4 && parts[1].equals("restaurants") && parts[3].equals("dishes")) {
            int restaurantId = Integer.parseInt(parts[2]);
            DishDTO dishDto = DishSerializer.jsonToDishDTO(body);
            restaurantFacade.addDish(dishDto.name, dishDto.price, restaurantId, dishDto.toppings, dishDto.diet, dishDto.dishType, dishDto.dishSubType, dishDto.picture);
            response.setStatus(201);
            response.setResponse("Dish successfully created");
        }

        // POST /restaurants/{restaurant_id}/schedules
        else if (parts.length == 4 && parts[1].equals("restaurants") && parts[3].equals("schedules")) {
            int restaurantId = Integer.parseInt(parts[2]);
            ScheduleDTO scheduleDto = ScheduleSerializer.jsonToScheduleDTO(body);
            restaurantFacade.addSchedule(restaurantId, scheduleDto.startTime.getHour(),
                    scheduleDto.startTime.getMinute(),
                    scheduleDto.endTime.getHour(),
                    scheduleDto.endTime.getMinute(),
                    DayOfWeek.valueOf(scheduleDto.dayOfWeek),
                    scheduleDto.capacity);
            response.setStatus(201);
            response.setResponse("Schedule successfully created");
        }

        return response;
    }


    protected Response handlePut(String[] parts, String body) throws IOException {

        Response response = new Response(404, "No route found");

        // PUT /restaurants/{restaurant_id}/dishes/{dish_id}
        if (parts.length == 5 && parts[1].equals("restaurants") && parts[3].equals("dishes")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int dishId = Integer.parseInt(parts[4]);
            DishDTO dishDto = DishSerializer.jsonToDishDTO(body);
            restaurantFacade.editDish(restaurantId, dishId, dishDto.name, dishDto.price, dishDto.toppings, dishDto.diet, dishDto.dishType, dishDto.dishSubType);
            response.setStatus(200);
            response.setResponse("Dish successfully updated");
        }

        // PUT /restaurants/{restaurant_id}/schedules/{schedule_id}/capacity
        else if (parts.length == 6 && parts[1].equals("restaurants") && parts[3].equals("schedules") && parts[5].equals("capacity")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            int newCapacity = Integer.parseInt(getValue(body, "capacity"));
            restaurantFacade.editScheduleCapacity(restaurantId, scheduleId, newCapacity);
            response.setStatus(200);
            response.setResponse("Schedule capacity updated successfully");
        }

        return response;
    }


    protected Response handleDelete(String[] parts) throws IOException {

        Response response = new Response(404, "No route found");

        // DELETE /restaurants/{restaurant_id}/dishes/{dish_id}
        if (parts.length == 5 && parts[1].equals("restaurants") && parts[3].equals("dishes")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int dishId = Integer.parseInt(parts[4]);
            this.restaurantFacade.removeDish(restaurantId, dishId);
            response.setStatus(200);
            response.setResponse("Dish successfully removed");
        }

        // DELETE /restaurants/{restaurant_id}/schedules/{schedule_id}
        if (parts.length == 5 && parts[1].equals("restaurants") && parts[3].equals("schedules")) {
            int restaurantId = Integer.parseInt(parts[2]);
            int scheduleId = Integer.parseInt(parts[4]);
            this.restaurantFacade.removeSchedule(scheduleId, restaurantId);
            response.setStatus(200);
            response.setResponse("Schedule successfully removed");

        }

        return response;
    }

}