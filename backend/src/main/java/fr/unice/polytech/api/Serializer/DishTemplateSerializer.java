package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import fr.unice.polytech.api.DTO.DishTemplateDTO;
import fr.unice.polytech.utils.logger.Logger;



public class DishTemplateSerializer extends AbstractSerializer{

    public static String DishTemplateDTOToJson(DishTemplateDTO DTO) {
        try {
            String result = mapper.writeValueAsString(DTO);
            Logger.moreInfo("DishTemplateSerializer to : " + result);
            return result;
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Error serializing dishTemplate to JSON", e);
        }
    }
}
