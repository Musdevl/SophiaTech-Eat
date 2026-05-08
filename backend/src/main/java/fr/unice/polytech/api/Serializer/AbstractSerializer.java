package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import exception.api.InvalidUserInput;

public class AbstractSerializer {

    protected static final ObjectMapper mapper = new ObjectMapper();

    public static String getValue(String json, String key) throws JsonProcessingException {
        System.out.println("JSON reçu: " + json); // DEBUG
        JsonNode node = mapper.readTree(json);
        System.out.println("Node: " + node); // DEBUG
        JsonNode valueNode = node.get(key);
        System.out.println("ValueNode pour '" + key + "': " + valueNode); // DEBUG
        if(valueNode == null){
            throw new InvalidUserInput("Key '" + key + "' not found in JSON");
        }
        return valueNode.asText();
    }

}
