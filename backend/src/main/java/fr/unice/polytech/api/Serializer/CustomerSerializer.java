package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import exception.api.InvalidUserInput;
import fr.unice.polytech.api.DTO.CustomerDTO;
import fr.unice.polytech.entities.customer.Customer;

public class CustomerSerializer extends AbstractSerializer{

    public static String customerNameToJson(Customer customer) {
        try{
            return mapper.writeValueAsString(customer);
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    public static CustomerDTO jsonToCustomerDTO(String json) throws JsonProcessingException {
        try{
            if(json.isEmpty() || json.equals("{}")){
                throw new InvalidUserInput("Bad json format");
            }
            return mapper.readValue(json, CustomerDTO.class);
        }
        catch(Exception e){
            throw new InvalidUserInput("Error deserializing Customer Name JSON");
        }
    }

}
