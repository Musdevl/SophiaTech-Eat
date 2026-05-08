package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import exception.api.InvalidUserInput;
import fr.unice.polytech.api.DTO.ScheduleDTO;
import fr.unice.polytech.entities.restaurant.Schedule;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScheduleSerializer extends AbstractSerializer {

    public static String schedulesToJson(Schedule schedule){
        try {
            return mapper.writeValueAsString(schedule);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing schedule to JSON", e);
        }
    }

    public static String schedulesToJson(List<Schedule> schedules) {
        try {
            // Allow Jackson to serialize LocalTime
            mapper.registerModule(new JavaTimeModule());
            // Get the right format for parsing later
            mapper.disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
            Map<String, Object> wrapper = new HashMap<>();
            wrapper.put("schedules", schedules);
            return mapper.writeValueAsString(wrapper);
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing schedule to JSON", e);
        }
    }

    public static ScheduleDTO jsonToScheduleDTO(String json) {
        try {
            // Allow Jackson to serialize LocalTime
            if(json.isEmpty() || json.equals("{}")){
                throw new InvalidUserInput("Bad json format");
            }
            mapper.registerModule(new JavaTimeModule());
            return mapper.readValue(json, ScheduleDTO.class);
        } catch (JsonProcessingException e) {
            throw new InvalidUserInput("Error deserializing schedule JSON");
        }
    }

    public static String capacityToJson(int capacity){
        return "{\"capacity\":"+capacity+"}";
    }

}
