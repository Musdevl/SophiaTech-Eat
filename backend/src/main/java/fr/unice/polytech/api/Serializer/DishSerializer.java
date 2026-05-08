package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import exception.api.InvalidUserInput;
import fr.unice.polytech.api.DTO.DishDTO;
import fr.unice.polytech.entities.dish.Dish;
import fr.unice.polytech.entities.restaurant.Restaurant;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DishSerializer extends AbstractSerializer{

    public static String dishesToJson(List<Dish> dishes) {
        try {
            Map<String, Object> wrapper = new HashMap<>();
            wrapper.put("dishes", dishes);
            return mapper.writeValueAsString(wrapper);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing dishes to JSON", e);
        }
    }


    public static String dishToJson(Dish dish) {
        try {
            return mapper.writeValueAsString(dish);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing dish to JSON", e);
        }
    }


    public static DishDTO jsonToDishDTO(String json) {
        try {
            if(json.isEmpty() || json.equals("{}")){
                throw new InvalidUserInput("Bad json format");
            }
            return mapper.readValue(json, DishDTO.class);
        } catch (Exception e) {
            throw new InvalidUserInput("Error deserializing Dish JSON");
        }
    }

    public static String dishIdsToJson(List<Integer> indexes){
        try {
            return mapper.writeValueAsString(indexes);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing dishes id from to JSON", e);
        }
    }

    public static ArrayList<Integer> jsonToDishIds(String json) {
        try {
            return mapper.readValue(json, new TypeReference<ArrayList<Integer>>() {});
        } catch (JsonProcessingException e) {
            throw new InvalidUserInput("Error deserializing JSON to dishes id list");
        }
    }

}
