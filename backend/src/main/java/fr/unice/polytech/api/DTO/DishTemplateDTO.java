package fr.unice.polytech.api.DTO;

import fr.unice.polytech.entities.dish.DietInformation;
import fr.unice.polytech.entities.dish.DishSubType;
import fr.unice.polytech.entities.dish.DishType;

import java.util.List;

public class DishTemplateDTO {

    public String name;
    public DishType dishType;
    public DishSubType dishSubType;
    public String url;
    public List<DietInformation> dietInformation;


    public DishTemplateDTO(){
        // Pour serializer de Jackson
    }

    public DishTemplateDTO(String name, DishType dishType, DishSubType dishSubType, String url, List<DietInformation> dietInformation) {
        this.name = name;
        this.dishType = dishType;
        this.dishSubType = dishSubType;
        this.url = url;
        this.dietInformation = dietInformation;
    }
}
