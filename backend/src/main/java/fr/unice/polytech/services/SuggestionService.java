package fr.unice.polytech.services;

import fr.unice.polytech.api.DTO.DishTemplateDTO;
import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.dish.DishSubType;
import fr.unice.polytech.entities.dish.DishType;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class SuggestionService {


    public Optional<DishTemplateDTO> suggestTemplate(String dishName){
        if(Objects.equals(dishName.toLowerCase(), "salade")){
            return Optional.of(new DishTemplateDTO(
                    "Salade",
                    DishType.STARTER,
                    DishSubType.SALAD,
                    "https://courses.monoprix.fr/images-v3/0c44253f-c4a3-4340-9d37-d41e42b9d14a/8f0b3615-e323-4cd5-b337-dd30866bcabc/500x500.jpg",
                    List.of(DietInformation.VEGETARIAN, DietInformation.VEGAN)
            ));
        }
        return Optional.empty();
    }

    public Optional<DishTemplateDTO> suggestTemplateFromPicture(String picture_value){
        if(Objects.equals(picture_value.toLowerCase(), "test")){
            return Optional.of(new DishTemplateDTO(
                    "Salade",
                    DishType.STARTER,
                    DishSubType.SALAD,
                    "https://courses.monoprix.fr/images-v3/0c44253f-c4a3-4340-9d37-d41e42b9d14a/8f0b3615-e323-4cd5-b337-dd30866bcabc/500x500.jpg",
                    List.of(DietInformation.VEGETARIAN, DietInformation.VEGAN)
            ));
        }
        return Optional.empty();
    }

}
