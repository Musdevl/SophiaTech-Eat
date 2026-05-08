package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.core.type.TypeReference;
import exception.api.InvalidUserInput;
import fr.unice.polytech.api.DTO.OrderDTO;
import fr.unice.polytech.entities.order.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderSerializer extends AbstractSerializer {


    public static String orderToJson(Order order) {
        try {
            return mapper.writeValueAsString(order);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing order to JSON", e);
        }
    }

    public static OrderDTO jsonToOrderDTO(String json) {
        try {
            if(json.isEmpty() || json.equals("{}")){
                throw new InvalidUserInput("Bad json format");
            }
            return mapper.readValue(json, OrderDTO.class);
        } catch (Exception e) {
            throw new InvalidUserInput("Error deserializing order Input JSON");
        }
    }

    public static String ordersStringToJSON(List<String> orders){
        try {
            return mapper.writeValueAsString(orders);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing orders to JSON", e);
        }
    }

    public static String orderIdToJson(int orderId){
        return "{ \"orderId\" : " + orderId + "}";
    }

}
