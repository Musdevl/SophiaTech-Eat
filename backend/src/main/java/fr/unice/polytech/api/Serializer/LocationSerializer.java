package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import fr.unice.polytech.entities.order.Location;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LocationSerializer extends AbstractSerializer {

    public static String locationToJson(List<Location> locations) {
        try {
            Map<String, Object> wrapper = new HashMap<>();
            wrapper.put("locations", locations);
            return mapper.writeValueAsString(wrapper);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing locations to JSON", e);
        }
    }
}