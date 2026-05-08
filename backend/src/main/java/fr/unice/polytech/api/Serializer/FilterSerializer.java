package fr.unice.polytech.api.Serializer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import exception.api.InvalidUserInput;
import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.filter.*;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class FilterSerializer extends AbstractSerializer{

    public FilterSerializer() { super(); }

    public static List<Filter> fromJson(String json) throws JsonProcessingException {

        try {
            JsonNode root = mapper.readTree(json);

            List<Filter> filters = new ArrayList<>();

            // PriceRangeFilter
            if (root.has("PriceFilter")) {
                JsonNode priceNode = root.get("PriceFilter");
                float min = priceNode.has("minprice") ? priceNode.get("minprice").floatValue() : 0;
                float max = priceNode.has("maxprice") ? priceNode.get("maxprice").floatValue() : 9999;

                PriceRangeFilter filter = new PriceRangeFilter();
                filter.setMin(min);
                filter.setMax(max);

                filters.add(filter);
            }

            // --- AvailabilityFilter ---AvailabiltyFilter
            if (root.has("AvailabilityFilter")) {
                JsonNode availNode = root.get("AvailabilityFilter");
                int hour = availNode.has("hour") ? availNode.get("hour").intValue() : LocalTime.now().getHour();
                int minute = availNode.has("minute") ? availNode.get("minute").intValue() : LocalTime.now().getMinute();

                AvailabilityFilter availabilityFilter = new AvailabilityFilter();
                availabilityFilter.setTime(hour, minute);

                filters.add(availabilityFilter);
            }

            // --- CookingTypeFilter ---
            if (root.has("CookingTypeFilter")) {
                JsonNode cookingNode = root.get("CookingTypeFilter");
                List<String> cookingTypes = new ArrayList<>();
                if (cookingNode.isArray()) {
                    for (JsonNode node : cookingNode) {
                        cookingTypes.add(node.asText());
                    }
                }

                CookingTypeFilter cookingTypeFilter = new CookingTypeFilter();
                cookingTypeFilter.setCookingTypes(cookingTypes);

                filters.add(cookingTypeFilter);
            }



            // --- EstablishmentTypeFilter ---
            if (root.has("EstablishmentTypeFilter")) {
                JsonNode estNode = root.get("EstablishmentTypeFilter");
                List<String> establishmentTypes = new ArrayList<>();
                if (estNode.isArray()) {
                    for (JsonNode node : estNode) {
                        establishmentTypes.add(node.asText());
                    }
                }

                EstablishmentTypeFilter estFilter = new EstablishmentTypeFilter();
                estFilter.setEstablishmentTypes(establishmentTypes);

                filters.add(estFilter);
            }


            // --- SpecificDishFilter ---
            if (root.has("SpecificDishFilter")) {
                JsonNode dishNode = root.get("SpecificDishFilter");
                String dishName = dishNode.has("name") ? dishNode.get("name").asText() : "";

                SpecificDishFilter specificDishFilter = new SpecificDishFilter();
                specificDishFilter.setDietInfo(DietInformation.valueOf(dishName.toUpperCase()));

                filters.add(specificDishFilter);
            }

            return filters;
        }
        catch (JsonProcessingException e){
            throw new InvalidUserInput("Json input is not correct");
        }
    }
}
