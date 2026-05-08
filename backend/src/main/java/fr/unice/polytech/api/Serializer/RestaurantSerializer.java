package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import exception.api.InvalidUserInput;
import fr.unice.polytech.api.DTO.OrderDTO;
import fr.unice.polytech.api.DTO.RestaurantDTO;
import fr.unice.polytech.entities.restaurant.Restaurant;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static fr.unice.polytech.api.Serializer.AbstractSerializer.mapper;

public class RestaurantSerializer {

    public static String restaurantsToJson(List<Restaurant> restaurants) {
        try {
            Map<String, Object> wrapper = new HashMap<>();
            wrapper.put("restaurants", restaurants);
            return mapper.writeValueAsString(wrapper);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing restaurants to JSON");
        }
    }

    public static RestaurantDTO jsonToRestaurantDTO(String json) {
        try {
            if(json.isEmpty() || json.equals("{}")){
                throw new InvalidUserInput("Bad json format");
            }
            return mapper.readValue(json, RestaurantDTO.class);
        } catch (JsonProcessingException e) {
            throw new InvalidUserInput("Error deserializing Restaurant Input JSON");
        }
    }

    public static String restaurantsToJson(Restaurant restaurant) {
        try {
            return mapper.writeValueAsString(restaurant);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing restaurant to JSON", e);
        }
    }
}
